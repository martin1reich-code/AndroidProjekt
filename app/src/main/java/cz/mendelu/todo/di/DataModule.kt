package cz.mendelu.todo.di

import android.content.Context
import cz.mendelu.todo.database.ITasksLocalRepository
import cz.mendelu.todo.database.TasksDao
import cz.mendelu.todo.database.TasksDatabase
import cz.mendelu.todo.database.TasksLocalRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TasksDatabase {
        return TasksDatabase.getDatabase(context)
    }
}