package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BodyMetricDao {

    @Insert
    suspend fun insert(metric: BodyMetricEntity)

    @Query("SELECT * FROM body_metrics ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<BodyMetricEntity>>
}
