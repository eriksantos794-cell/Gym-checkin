package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fitness_goals")
data class FitnessGoalEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val monthlyCheckinGoal: Int,
    val weeklyCheckinGoal: Int,
    val dailyWaterGoalMl: Int?,
    val createdAt: Long = System.currentTimeMillis()
)
