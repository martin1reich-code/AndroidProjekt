package cz.mendelu.pef.project.database

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SongLocalRepositoryImpl @Inject constructor(private val SongsDao: SongsDao) : ISongLocalRepository {

    override suspend fun insert(song: Song) {
        return SongsDao.insert(song)
    }

    override fun getAll(): Flow<List<Song>> {
        return SongsDao.getAll()
    }

    override suspend fun update(song: Song){
        SongsDao.update(song)
    }
    override suspend fun getById(id: Long): Song {
        return SongsDao.getById(id)
    }
    override suspend fun delete(song: Song) {
        SongsDao.delete(song)
    }
    override suspend fun getPreviousValidSongId(currentId: Long): Long? {
        var current = currentId - 1L
        while (current > 0) {
            val song = SongsDao.getById(current)
            if (song != null) {
                return current
            }
            current--
        }
        return null
    }
    override suspend fun getNextValidSongId(currentId: Long): Long? {
        val maxId = SongsDao.getMaxSongId() ?: return null
        var current = currentId + 1L
        while (current <= maxId) {
            val song = SongsDao.getById(current)
            if (song != null) {
                return current
            }
            current++
        }
        return null
    }


}

