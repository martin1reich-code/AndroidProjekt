package cz.mendelu.pef.todo.di

import android.content.Context
import cz.mendelu.pef.todo.database.ITasksLocalRepository
import cz.mendelu.pef.todo.database.TasksDao
import cz.mendelu.pef.todo.database.TasksDatabase
import cz.mendelu.pef.todo.database.TasksLocalRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TasksDatabase {
        return TasksDatabase.getDatabase(context)
    }
}