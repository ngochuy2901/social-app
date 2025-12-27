package com.facebook_mobile.data.repository

import com.facebook_mobile.data.service.FriendService
import com.facebook_mobile.data.model.Friend
import retrofit2.Response

class FriendRepository(private val friendService: FriendService) {
    //    suspend fun addFriend(friend: Friend): Result<Friend> {
//        return try {
//            val response = friendService.addFriend(friend)
//            if (response.isSuccessful) {
//                Result.success(response.body()!!)
//            } else {
//                val errorMessage = response.errorBody()?.string() ?: "Unknown error"
//                Result.failure(Exception("Error ${response.code()}: $errorMessage"))
//            }
//        } catch (e: Exception) {
//            Result.failure(e)
//        }
//    }
    suspend fun addFriend(friend: Friend): Response<Friend> {
        return friendService.addFriend(friend)
    }
}