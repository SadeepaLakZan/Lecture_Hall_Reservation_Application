package com.example.lecturehallreservationapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val userId: String,
    val passwordHash: String,
    val name: String,
    val department: String
)
