package com.example.lecturehallreservationapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "schedules")
data class ScheduleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val hallName: String,
    val date: String,
    val time: String,
    val department: String,
    val status: String, // "Confirmed" or "Cancelled"
    val bookedBy: String
)
