package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CheckinDao {

    @Query("SELECT * FROM checkins ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<CheckinEntity>>

    @Query("SELECT * FROM checkins WHERE id = :id LIMIT 1")
    suspend fun findById(id: Long): CheckinEntity?

    @Query("SELECT * FROM checkins WHERE placeId = :placeId AND dayKey = :dayKey ORDER BY createdAt DESC LIMIT 1")
    suspend fun latestForPlaceDay(placeId: String, dayKey: String): CheckinEntity?

    @Query("SELECT * FROM checkins WHERE dayKey = :dayKey AND status = 'CONFIRMADO' ORDER BY createdAt DESC LIMIT 1")
    suspend fun latestConfirmedForDay(dayKey: String): CheckinEntity?

    @Insert
    suspend fun insert(entity: CheckinEntity): Long

    @Update
    suspend fun update(entity: CheckinEntity)

    @Delete
    suspend fun delete(entity: CheckinEntity)
}
