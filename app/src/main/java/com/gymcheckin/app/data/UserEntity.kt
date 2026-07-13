package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val email: String,
    val nome: String,
    val senhaHash: String,
    val senhaSalt: String,
    val createdAt: Long = System.currentTimeMillis()
)
