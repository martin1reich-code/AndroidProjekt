package com.example.ukol1.database

import javax.inject.Inject

class PasswordsLoxalREpositryImpl @Inject constructor(private val tasksDao: PasswordsDao) : IPasswordRepository {

    override suspend fun insert(password: Password) {
        return tasksDao.insert(password)
    }

    override suspend fun getPassword(): Password {
        return tasksDao.getPassword()
    }
}