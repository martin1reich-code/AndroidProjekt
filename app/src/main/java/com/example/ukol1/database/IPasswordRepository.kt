package com.example.ukol1.database

interface IPasswordRepository {
    suspend fun insert(password: Password)
    suspend fun getPassword() : Password
}