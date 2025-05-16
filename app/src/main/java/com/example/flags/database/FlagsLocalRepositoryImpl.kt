package cz.mendelu.pef.test10_4.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FlagsLocalRepositoryImpl @Inject constructor(private val blodetestsDao: FlagsDao) : IFlagsLocalRepository {

    override suspend fun insert(flag: Flag) {
        return blodetestsDao.insert(flag)
    }

    override fun getAll(): Flow<List<Flag>> {
        return blodetestsDao.getAll()
    }

}