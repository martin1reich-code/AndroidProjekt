package cz.mendelu.pef.test10_4.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Flag::class], version = 1, exportSchema = true)
abstract class FlagsDatabase : RoomDatabase() {

    abstract fun FlagsDao(): FlagsDao

    companion object {
        private var INSTANCE: FlagsDatabase? = null
        fun getDatabase(context: Context): FlagsDatabase {
            if (INSTANCE == null) {
                synchronized(FlagsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            FlagsDatabase::class.java,
                            "Flags_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}