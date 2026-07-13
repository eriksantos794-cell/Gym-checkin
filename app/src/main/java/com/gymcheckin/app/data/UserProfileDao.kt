package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProfileDao {

    @Upsert
    suspend fun upsert(profile: UserProfileEntity)

    @Query("SELECT * FROM user_profile WHERE id = ${UserProfileEntity.FIXED_ID} LIMIT 1")
    fun observeProfile(): Flow<UserProfileEntity?>
}
