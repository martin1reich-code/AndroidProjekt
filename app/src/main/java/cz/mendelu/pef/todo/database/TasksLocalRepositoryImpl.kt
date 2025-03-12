package cz.mendelu.pef.todo.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TasksLocalRepositoryImpl @Inject constructor(private val tasksDao: TasksDao) : ITasksLocalRepository {

    override suspend fun insert(task: Task) {
        return tasksDao.insert(task)
    }

    override fun getAll(): Flow<List<Task>> {
        return tasksDao.getAll()
    }

}