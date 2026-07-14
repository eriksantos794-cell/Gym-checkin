package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionScanDao {

    @Query("SELECT * FROM nutrition_scans ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<NutritionScanEntity>>

    @Insert
    suspend fun insert(scan: NutritionScanEntity)

    @Delete
    suspend fun delete(scan: NutritionScanEntity)
}
