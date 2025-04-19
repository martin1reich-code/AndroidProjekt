package cz.mendelu.pef.project.di


import cz.mendelu.pef.project.database.SongsDao
import cz.mendelu.pef.project.database.SongLocalRepositoryImpl
import cz.mendelu.pef.project.database.ISongLocalRepository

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
    fun provideRepository(dao: SongsDao): ISongLocalRepository {
        return SongLocalRepositoryImpl(dao)
    }
}