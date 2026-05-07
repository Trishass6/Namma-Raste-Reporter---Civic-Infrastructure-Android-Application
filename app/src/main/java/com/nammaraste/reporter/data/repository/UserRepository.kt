package com.nammaraste.reporter.data.repository

import com.nammaraste.reporter.data.db.dao.UserDao
import com.nammaraste.reporter.data.db.entity.User

class UserRepository(private val dao: UserDao) {

    suspend fun insertUser(user: User): Long = dao.insertUser(user)

    suspend fun getUserByEmail(email: String): User? = dao.getUserByEmail(email)

    suspend fun getUserById(id: Long): User? = dao.getUserById(id)

    suspend fun updateName(id: Long, name: String) = dao.updateName(id, name)
}
