package cz.mendelu.pef.di

import cz.mendelu.pef.database.IKnowledgesLocalRepository
import cz.mendelu.pef.database.KnowledgesDao
import cz.mendelu.pef.database.KnowledgesLocalRepositoryImpl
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
    fun provideRepository(dao: KnowledgesDao): IKnowledgesLocalRepository {
        return KnowledgesLocalRepositoryImpl(dao)
    }

}