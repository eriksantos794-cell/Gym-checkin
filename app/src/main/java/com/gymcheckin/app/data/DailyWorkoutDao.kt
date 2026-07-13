package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyWorkoutDao {

    @Query("SELECT * FROM daily_workouts ORDER BY dateKey DESC")
    fun observeAll(): Flow<List<DailyWorkoutEntity>>

    @Query("SELECT * FROM daily_workouts WHERE dateKey = :dateKey LIMIT 1")
    suspend fun findByDate(dateKey: String): DailyWorkoutEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: DailyWorkoutEntity)
}
