package com.gymcheckin.app.location

import android.content.Context
import android.location.Location
import android.util.Log
import com.google.android.gms.maps.model.LatLng
import com.google.android.libraries.places.api.Places
import com.google.android.libraries.places.api.model.CircularBounds
import com.google.android.libraries.places.api.model.Place
import com.google.android.libraries.places.api.net.PlacesClient
import com.google.android.libraries.places.api.net.SearchNearbyRequest
import kotlinx.coroutines.tasks.await

class NearbyGymFinder(context: Context) {

    private val appContext = context.applicationContext
    private val placesClient: PlacesClient by lazy { Places.createClient(appContext) }

    suspend fun findNearestGym(location: Location): GymCandidate? {
        if (!Places.isInitialized()) {
            Log.w("GymCheckIn", "Places SDK não inicializado.")
            return null
        }

        val searchArea = CircularBounds.newInstance(
            LatLng(location.latitude, location.longitude),
            SEARCH_RADIUS_METERS.toDouble()
        )

        val fields = listOf(
            Place.Field.ID,
            Place.Field.DISPLAY_NAME,
            Place.Field.LAT_LNG,
            Place.Field.ADDRESS,
            Place.Field.TYPES
        )

        val request = SearchNearbyRequest.builder(searchArea, fields)
            .setIncludedTypes(
                listOf(
                    "gym",
                    "fitness_center",
                    "sports_club",
                    "sports_complex"
                )
            )
            .setMaxResultCount(5)
            .setRankPreference(SearchNearbyRequest.RankPreference.DISTANCE)
            .build()

        val response = placesClient.searchNearby(request).await()

        return response.places
            .mapNotNull { it.toCandidate(location) }
            .filter { it.distanceMeters <= MAX_VALID_DISTANCE_METERS }
            .minByOrNull { it.distanceMeters }
    }

    private fun Place.toCandidate(userLocation: Location): GymCandidate? {
        val placeId = id ?: return null
        val coordinates = latLng ?: return null
        val result = FloatArray(1)

        Location.distanceBetween(
            userLocation.latitude,
            userLocation.longitude,
            coordinates.latitude,
            coordinates.longitude,
            result
        )

        return GymCandidate(
            placeId = placeId,
            name = displayName ?: "Academia próxima",
            address = address,
            latitude = coordinates.latitude,
            longitude = coordinates.longitude,
            distanceMeters = result[0],
            types = types?.map { it.name } ?: emptyList()
        )
    }

    companion object {
        private const val SEARCH_RADIUS_METERS = 150
        private const val MAX_VALID_DISTANCE_METERS = 150f
    }
}
