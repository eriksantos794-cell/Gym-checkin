package com.gymcheckin.app

import android.app.Application
import android.util.Log
import com.gymcheckin.app.notification.CheckinNotificationHelper
import com.google.android.libraries.places.api.Places
import java.util.Locale

class GymCheckInApp : Application() {

    override fun onCreate() {
        super.onCreate()

        CheckinNotificationHelper.createChannels(this)

        val apiKey = BuildConfig.PLACES_API_KEY
        if (apiKey.isBlank() || apiKey == "DEFAULT_API_KEY") {
            Log.w("GymCheckIn", "PLACES_API_KEY não configurada.")
            return
        }

        try {
            if (!Places.isInitialized()) {
                Places.initializeWithNewPlacesApiEnabled(
                    applicationContext,
                    apiKey,
                    Locale("pt", "BR")
                )
            }
        } catch (error: Throwable) {
            Log.e("GymCheckIn", "Erro ao inicializar Places SDK.", error)
        }
    }
}
