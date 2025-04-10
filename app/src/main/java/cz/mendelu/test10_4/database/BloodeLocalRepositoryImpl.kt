package cz.mendelu.pef.test10_4.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class BloodeLocalRepositoryImpl @Inject constructor(private val blodetestsDao: Blode_testsDao) : IBloodeLocalRepository {

    override suspend fun insert(blodetest: Blode_test) {
        return blodetestsDao.insert(blodetest)
    }

    override fun getAll(): Flow<List<Blode_test>> {
        return blodetestsDao.getAll()
    }

}