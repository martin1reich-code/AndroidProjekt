package cz.mendelu.pef.di

import cz.mendelu.pef.database.KnowledgesDao
import cz.mendelu.pef.database.KnowledgesDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DaoModule {

    @Provides
    @Singleton
    fun provideDao(knowledgesDatabase: KnowledgesDatabase): KnowledgesDao {
        return knowledgesDatabase.tasksDao()
    }

}