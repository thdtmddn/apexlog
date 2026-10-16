package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [RacingSession::class], version = 2, exportSchema = false)
abstract class RacingDatabase : RoomDatabase() {

    abstract fun racingSessionDao(): RacingSessionDao

    companion object {
        @Volatile
        private var INSTANCE: RacingDatabase? = null

        fun getDatabase(context: Context): RacingDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RacingDatabase::class.java,
                    "racing_sessions.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
