package com.example.ukol1.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PasswordsDao {
    @Insert
    suspend fun insert(password: Password)

    @Query("SELECT * FROM passwords ORDER BY id DESC LIMIT 1")
    suspend fun getPassword() : Password

}