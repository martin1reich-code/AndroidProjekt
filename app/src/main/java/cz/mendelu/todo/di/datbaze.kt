package cz.mendelu.todo.di

import cz.mendelu.todo.database.ITasksLocalRepository
import cz.mendelu.todo.database.TasksDao
import cz.mendelu.todo.database.TasksDatabase
import cz.mendelu.todo.database.TasksLocalRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaModule {
    @Provides
    @Singleton
    fun provideRepository(database: TasksDatabase): TasksDao {
        return database.tasksDao()
    }
}