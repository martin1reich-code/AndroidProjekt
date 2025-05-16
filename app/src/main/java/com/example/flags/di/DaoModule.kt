package cz.mendelu.pef.test10_4.di

import cz.mendelu.pef.test10_4.database.FlagsDao
import cz.mendelu.pef.test10_4.database.FlagsDatabase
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
    fun provideDao(database: FlagsDatabase): FlagsDao {
        return database.FlagsDao()
    }
}