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

    override suspend fun updateSong(song: Song){
        SongsDao.updateSong(song)
    }


}