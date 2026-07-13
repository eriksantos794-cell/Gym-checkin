package com.gymcheckin.app.location

import android.Manifest
import android.annotation.SuppressLint
import android.app.Service
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.IBinder
import android.util.Log
import androidx.core.content.ContextCompat
import com.gymcheckin.app.data.AppDatabase
import com.gymcheckin.app.data.CheckinEntity
import com.gymcheckin.app.notification.CheckinNotificationHelper
import com.gymcheckin.app.util.DateKeys
import com.gymcheckin.app.util.PermissionUtils
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.util.concurrent.ConcurrentHashMap

class GymMonitoringService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var gymFinder: NearbyGymFinder
    private lateinit var notificationHelper: CheckinNotificationHelper

    private val suggestedToday = ConcurrentHashMap.newKeySet<String>()

    private var currentCandidate: GymCandidate? = null
    private var currentCandidateSince: Long = 0L

    private val callback = object : LocationCallback() {
        override fun onLocationResult(result: LocationResult) {
            result.lastLocation?.let { location ->
                scope.launch { handleLocation(location) }
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        gymFinder = NearbyGymFinder(this)
        notificationHelper = CheckinNotificationHelper(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(
            CheckinNotificationHelper.MONITORING_NOTIFICATION_ID,
            notificationHelper.buildMonitoringNotification()
        )

        if (!PermissionUtils.hasLocationPermission(this)) {
            stopSelf()
            return START_NOT_STICKY
        }

        startLocationUpdates()
        return START_STICKY
    }

    override fun onDestroy() {
        fusedLocationClient.removeLocationUpdates(callback)
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null

    @SuppressLint("MissingPermission")
    private fun startLocationUpdates() {
        val request = LocationRequest.Builder(
            Priority.PRIORITY_BALANCED_POWER_ACCURACY,
            LOCATION_INTERVAL_MS
        )
            .setMinUpdateIntervalMillis(MIN_LOCATION_INTERVAL_MS)
            .build()

        if (
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED
        ) {
            stopSelf()
            return
        }

        fusedLocationClient.requestLocationUpdates(request, callback, mainLooper)
    }

    private suspend fun handleLocation(location: Location) {
        if (location.hasAccuracy() && location.accuracy > MAX_ACCEPTED_ACCURACY_METERS) {
            Log.d("GymCheckIn", "Localização ignorada por precisão baixa: ${location.accuracy}m")
            return
        }

        val candidate = try {
            gymFinder.findNearestGym(location)
        } catch (error: Throwable) {
            Log.e("GymCheckIn", "Erro ao procurar academia próxima.", error)
            null
        }

        if (candidate == null) {
            currentCandidate = null
            currentCandidateSince = 0L
            return
        }

        val now = System.currentTimeMillis()

        if (currentCandidate == null || currentCandidate?.placeId != candidate.placeId) {
            currentCandidate = candidate
            currentCandidateSince = now
            Log.d("GymCheckIn", "Academia candidata detectada: ${candidate.name}")
            return
        }

        if (now - currentCandidateSince < MIN_STAY_MS) {
            return
        }

        suggestIfAllowed(candidate, currentCandidateSince, now)
    }

    private suspend fun suggestIfAllowed(candidate: GymCandidate, detectedAt: Long, suggestedAt: Long) {
        val dayKey = DateKeys.today()
        val antiSpamKey = "${candidate.placeId}-$dayKey"

        if (suggestedToday.contains(antiSpamKey)) return

        val dao = AppDatabase.get(this).checkinDao()
        val existing = dao.latestForPlaceDay(candidate.placeId, dayKey)

        if (existing != null) {
            suggestedToday.add(antiSpamKey)
            return
        }

        val eventId = dao.insert(
            CheckinEntity(
                placeId = candidate.placeId,
                academiaNome = candidate.name,
                endereco = candidate.address,
                latitude = candidate.latitude,
                longitude = candidate.longitude,
                distanciaMetros = candidate.distanceMeters,
                status = CheckinEntity.STATUS_SUGERIDO,
                origem = CheckinEntity.ORIGEM_LOCALIZACAO,
                dayKey = dayKey,
                detectedAt = detectedAt,
                suggestedAt = suggestedAt,
                confirmedAt = null
            )
        )

        notificationHelper.showCheckinSuggestion(eventId, candidate.name)
        suggestedToday.add(antiSpamKey)
    }

    companion object {
        private const val LOCATION_INTERVAL_MS = 2 * 60 * 1000L
        private const val MIN_LOCATION_INTERVAL_MS = 60 * 1000L

        private const val MIN_STAY_MS = 10 * 60 * 1000L
        private const val MAX_ACCEPTED_ACCURACY_METERS = 120f
    }
}
