package com.example.loginroomdemo.repository

import com.example.loginroomdemo.data.User
import com.example.loginroomdemo.data.UserDao

class UserRepository(private val userDao: UserDao) {

    suspend fun registerUser(user: User) {
        userDao.registerUser(user)
    }

    suspend fun login(email: String, password: String): User? {
        return userDao.login(email, password)
    }
}