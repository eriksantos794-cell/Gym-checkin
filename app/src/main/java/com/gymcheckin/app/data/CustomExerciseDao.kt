package com.gymcheckin.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomExerciseDao {

    @Query("SELECT * FROM custom_exercises ORDER BY diaSemana, id")
    fun observeAll(): Flow<List<CustomExerciseEntity>>

    @Insert
    suspend fun insert(exercise: CustomExerciseEntity)

    @Delete
    suspend fun delete(exercise: CustomExerciseEntity)
}
