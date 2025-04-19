package cz.mendelu.pef.project.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "songs")
data class Song(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val artist: String,
    val albumCoverUri: String?,
    val filePath: String,
    val isFavorite: Boolean = false,
    val duration: Long = 0L,
    //val addedAt: Long = System.currentTimeMillis()
)
