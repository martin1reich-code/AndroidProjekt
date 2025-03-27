package com.example.ukol1.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Password::class], version = 1, exportSchema = true)
abstract class PasswordsDatabase : RoomDatabase() {

    abstract fun passwordsDao(): PasswordsDao

    companion object {
        private var INSTANCE: PasswordsDatabase? = null
        fun getDatabase(context: Context): PasswordsDatabase {
            if (INSTANCE == null) {
                synchronized(PasswordsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            PasswordsDatabase::class.java,
                            "passwords_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}