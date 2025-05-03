package cz.mendelu.pef.test10_4.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Blode_test")
data class Blode_test(
    var disatolicky: String,
    var systolicky: String
) {
    @PrimaryKey(autoGenerate = true)
    var id: Long? = null
}
