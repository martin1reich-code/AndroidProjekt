package cz.mendelu.todo.di

import androidx.room.Dao
import cz.mendelu.todo.database.ITasksLocalRepository
import cz.mendelu.todo.database.TasksDao
import cz.mendelu.todo.database.TasksLocalRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideRepository(dao: TasksDao): ITasksLocalRepository{
        return TasksLocalRepositoryImpl(dao)
    }
}