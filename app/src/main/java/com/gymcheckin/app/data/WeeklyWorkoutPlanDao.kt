package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface WeeklyWorkoutPlanDao {

    @Upsert
    suspend fun upsert(plan: WeeklyWorkoutPlanEntity)

    @Query("SELECT * FROM weekly_workout_plan WHERE id = ${WeeklyWorkoutPlanEntity.FIXED_ID} LIMIT 1")
    fun observePlan(): Flow<WeeklyWorkoutPlanEntity?>
}
