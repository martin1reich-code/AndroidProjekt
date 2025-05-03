package cz.mendelu.pef.test10_4.di

import cz.mendelu.pef.test10_4.database.Blode_testsDao
import cz.mendelu.pef.test10_4.database.Blode_testsDatabase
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
    fun provideDao(database: Blode_testsDatabase): Blode_testsDao {
        return database.Blode_testsDao()
    }
}