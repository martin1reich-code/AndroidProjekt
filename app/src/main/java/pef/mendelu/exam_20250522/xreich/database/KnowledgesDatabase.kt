package cz.mendelu.pef.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Knowledge::class], version = 2, exportSchema = true)
abstract class KnowledgesDatabase : RoomDatabase() {

    abstract fun tasksDao(): KnowledgesDao

    companion object {
        private var INSTANCE: KnowledgesDatabase? = null

        fun getDatabase(context: Context): KnowledgesDatabase {
            if (INSTANCE == null) {
                synchronized(KnowledgesDatabase::class.java) {
                    if (INSTANCE == null) {
                        INSTANCE = Room.databaseBuilder(
                            context.applicationContext,
                            KnowledgesDatabase::class.java,
                            "knowledges_database"
                        ).fallbackToDestructiveMigration().build()
                    }
                }
            }
            return INSTANCE!!
        }


    }
}


