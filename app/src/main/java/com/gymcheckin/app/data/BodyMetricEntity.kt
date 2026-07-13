package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "body_metrics")
data class BodyMetricEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val heightMeters: Double,
    val weightKg: Double,
    val bmi: Double,
    val category: String,
    val createdAt: Long = System.currentTimeMillis()
)
