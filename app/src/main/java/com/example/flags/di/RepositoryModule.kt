package cz.mendelu.pef.test10_4.di


import cz.mendelu.pef.test10_4.database.FlagsDao
import cz.mendelu.pef.test10_4.database.FlagsLocalRepositoryImpl
import cz.mendelu.pef.test10_4.database.IFlagsLocalRepository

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
    fun provideRepository(dao: FlagsDao): IFlagsLocalRepository {
        return FlagsLocalRepositoryImpl(dao)
    }
}