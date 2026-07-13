package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Registro diário usado pelo dashboard/calendário.
 * Mantém marcações manuais de cardio, força, hidratação, observações e foto do treino.
 */
@Entity(tableName = "daily_workouts")
data class DailyWorkoutEntity(
    @PrimaryKey
    val dateKey: String,
    val cardioDone: Boolean = false,
    val strengthDone: Boolean = false,
    val waterGoalDone: Boolean = false,
    val waterMlConsumed: Int = 0,
    val workoutNotes: String = "",
    val photoUri: String? = null,
    val updatedAt: Long = System.currentTimeMillis()
)
