package cz.mendelu.pef.test10_4.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Blode_test::class], version = 1, exportSchema = true)
abstract class Blode_testsDatabase : RoomDatabase() {

    abstract fun Blode_testsDao(): Blode_testsDao

    companion object {
        private var INSTANCE: Blode_testsDatabase? = null
        fun getDatabase(context: Context): Blode_testsDatabase {
            if (INSTANCE == null) {
                synchronized(Blode_testsDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            Blode_testsDatabase::class.java,
                            "Blode_tests_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }
    }
}