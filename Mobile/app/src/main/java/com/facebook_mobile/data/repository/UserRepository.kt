package com.facebook_mobile.data.repository

import com.facebook_mobile.data.service.UserService
import com.facebook_mobile.data.model.User
import okhttp3.Response

class UserRepository(private val userService: UserService) {
    //get all users
    suspend fun getAllUsers(): List<User>? {
        val response = userService.getAllUsers()
        return if (response.isSuccessful) response.body() else null
    }

    suspend fun findUserByFullName(fullName : String) : List<User>? {
        val response = userService.findUserByFullName(fullName)
        return if (response.isSuccessful) response.body() else null
    }

    fun getUserById(id : Long) : User? {
        return userService.getUserById(id).body()
    }

    suspend fun loadUserProfile(): User? {
        return try {
            userService.loadUserProfile()
        } catch (e: Exception) {
            null
        }
    }

}