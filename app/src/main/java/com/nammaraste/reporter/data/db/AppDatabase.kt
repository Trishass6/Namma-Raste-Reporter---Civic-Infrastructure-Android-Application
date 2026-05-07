package com.nammaraste.reporter.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.nammaraste.reporter.data.db.dao.ComplaintDao
import com.nammaraste.reporter.data.db.dao.UserDao
import com.nammaraste.reporter.data.db.entity.Complaint
import com.nammaraste.reporter.data.db.entity.User

@Database(
    entities = [Complaint::class, User::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun complaintDao(): ComplaintDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_raste_db"
                ).build().also { INSTANCE = it }
            }
    }
}
