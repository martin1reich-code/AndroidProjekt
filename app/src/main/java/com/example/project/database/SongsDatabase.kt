package cz.mendelu.pef.project.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Song::class], version = 2, exportSchema = true)
abstract class SongsDatabase : RoomDatabase() {

    abstract fun SongsDao(): SongsDao

    companion object {
        private var INSTANCE: SongsDatabase? = null
        fun getDatabase(context: Context): SongsDatabase {
            if (INSTANCE == null) {
                synchronized(SongsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            SongsDatabase::class.java,
                            "Songs_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}