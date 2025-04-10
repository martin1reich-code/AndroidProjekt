package cz.mendelu.pef.test10_4.di


import cz.mendelu.pef.test10_4.database.Blode_testsDao
import cz.mendelu.pef.test10_4.database.BloodeLocalRepositoryImpl
import cz.mendelu.pef.test10_4.database.IBloodeLocalRepository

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
    fun provideRepository(dao: Blode_testsDao): IBloodeLocalRepository {
        return BloodeLocalRepositoryImpl(dao)
    }
}