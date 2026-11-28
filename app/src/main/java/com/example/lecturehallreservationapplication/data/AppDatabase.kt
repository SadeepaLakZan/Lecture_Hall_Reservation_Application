package com.example.lecturehallreservationapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [UserEntity::class, ScheduleEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun scheduleDao(): ScheduleDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lecture_hall_db"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateSeedData(database.scheduleDao(), database.userDao())
                    }
                }
            }
        }

        suspend fun populateSeedData(scheduleDao: ScheduleDao, userDao: UserDao) {
            userDao.insertUser(
                UserEntity(
                    userId = "student1",
                    passwordHash = com.example.lecturehallreservationapplication.util.SecurityUtil.sha256("password123"),
                    name = "John Doe",
                    department = "Computer Science"
                )
            )

            val sampleSchedules = listOf(
                ScheduleEntity(title = "Data Structures Lecture", hallName = "Lab A (Main Hall)", date = "2025-05-10", time = "09:00 AM - 11:00 AM", department = "Computer Science", status = "Confirmed", bookedBy = "student1"),
                ScheduleEntity(title = "AI & Machine Learning Lab", hallName = "Lab B (Tech Hub)", date = "2025-05-10", time = "11:30 AM - 01:30 PM", department = "Computer Science", status = "Confirmed", bookedBy = "student1"),
                ScheduleEntity(title = "Circuit Analysis", hallName = "Lecture Hall 1", date = "2025-05-11", time = "10:00 AM - 12:00 PM", department = "Electrical Eng", status = "Confirmed", bookedBy = "student1"),
                ScheduleEntity(title = "Thermodynamics Seminar", hallName = "Lecture Hall 2", date = "2025-05-12", time = "02:00 PM - 04:00 PM", department = "Mechanical Eng", status = "Confirmed", bookedBy = "student1"),
                ScheduleEntity(title = "Software Engineering Project Review", hallName = "Lab C (Innovation Center)", date = "2025-05-13", time = "01:00 PM - 03:00 PM", department = "Computer Science", status = "Confirmed", bookedBy = "student1")
            )
            for (schedule in sampleSchedules) {
                scheduleDao.insertSchedule(schedule)
            }
        }
    }
}
