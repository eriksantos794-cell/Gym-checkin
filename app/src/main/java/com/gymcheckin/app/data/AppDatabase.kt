package com.gymcheckin.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        CheckinEntity::class,
        BodyMetricEntity::class,
        FitnessGoalEntity::class,
        UserProfileEntity::class,
        WeeklyWorkoutPlanEntity::class,
        DailyWorkoutEntity::class,
        CustomExerciseEntity::class,
        NutritionScanEntity::class
    ],
    version = 10,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun checkinDao(): CheckinDao
    abstract fun bodyMetricDao(): BodyMetricDao
    abstract fun fitnessGoalDao(): FitnessGoalDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun weeklyWorkoutPlanDao(): WeeklyWorkoutPlanDao
    abstract fun dailyWorkoutDao(): DailyWorkoutDao
    abstract fun customExerciseDao(): CustomExerciseDao
    abstract fun nutritionScanDao(): NutritionScanDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gym_checkin.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
