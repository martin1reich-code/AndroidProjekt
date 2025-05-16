package cz.mendelu.pef.test10_4.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Flag")
data class Flag(
    var country: String,
    var numberColors: Int
) {
    @PrimaryKey(autoGenerate = true)
    var id: Long? = null
}
