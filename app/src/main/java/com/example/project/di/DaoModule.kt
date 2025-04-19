package cz.mendelu.pef.project.di

import cz.mendelu.pef.project.database.SongsDao
import cz.mendelu.pef.project.database.SongsDatabase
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
    fun provideDao(database: SongsDatabase): SongsDao {
        return database.SongsDao()
    }
}