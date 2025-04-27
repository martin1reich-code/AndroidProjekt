package com.example.ukol2.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TripRecord::class], version = 3, exportSchema = true)
abstract class TripRecordsDatabase : RoomDatabase() {

    abstract fun tasksDao(): TripRecordsDao

    companion object {
        private var INSTANCE: TripRecordsDatabase? = null
        fun getDatabase(context: Context): TripRecordsDatabase {
            if (INSTANCE == null) {
                synchronized(TripRecordsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            TripRecordsDatabase::class.java,
                            "TripRecords_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}