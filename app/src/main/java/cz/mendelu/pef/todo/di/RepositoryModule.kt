package cz.mendelu.pef.todo.di

import cz.mendelu.pef.todo.database.ITasksLocalRepository
import cz.mendelu.pef.todo.database.TasksDao
import cz.mendelu.pef.todo.database.TasksLocalRepositoryImpl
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
    fun provideRepository(dao: TasksDao): ITasksLocalRepository {
        return TasksLocalRepositoryImpl(dao)
    }
}