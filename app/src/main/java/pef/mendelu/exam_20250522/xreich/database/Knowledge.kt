package cz.mendelu.pef.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "knowledges")
data class Knowledge(

    @PrimaryKey(autoGenerate = true)
    var id: Long? = null,

    var question: String,
    var answer: String,
    var numberOfClick: Int =0,)

    {


}
