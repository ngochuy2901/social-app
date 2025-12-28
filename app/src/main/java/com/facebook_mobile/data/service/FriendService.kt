package com.facebook_mobile.data.service

import com.facebook_mobile.data.model.Friend
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface FriendService {
   @POST("friend")
   suspend fun addFriend(@Body friend: Friend): Response<Friend>
}