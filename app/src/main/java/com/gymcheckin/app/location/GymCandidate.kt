package com.gymcheckin.app.location

data class GymCandidate(
    val placeId: String,
    val name: String,
    val address: String?,
    val latitude: Double,
    val longitude: Double,
    val distanceMeters: Float,
    val types: List<String>
)
