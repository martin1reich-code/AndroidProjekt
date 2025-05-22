package cz.mendelu.pef.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class KnowledgesLocalRepositoryImpl @Inject constructor(private val dao: KnowledgesDao) : IKnowledgesLocalRepository {

    override suspend fun insert(knowledge: Knowledge) {
        return dao.insert(knowledge)
    }

    override fun getAll(): Flow<List<Knowledge>> {
        return dao.getAll()
    }



    override suspend fun update(knowledge: Knowledge) {
        dao.update(knowledge)
    }



    override suspend fun getById(id: Long): Knowledge {
        return dao.getById(id)
    }

}