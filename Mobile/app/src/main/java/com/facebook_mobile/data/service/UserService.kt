package com.facebook_mobile.data.service

import com.facebook_mobile.data.model.AuthResponse
import com.facebook_mobile.data.model.LoginRequest
import com.facebook_mobile.data.model.User
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

interface UserService {
    @POST("users/login")
    fun login(@Body request: LoginRequest): Call<AuthResponse>

    @POST("users/register")
    fun register(@Body user: User) : Call<User>
    //get all user
    @GET(value = "users") suspend fun getAllUsers() : Response<List<User>>

    @POST("users/find_by_full_name")
    suspend fun findUserByFullName(@Query("fullName") fullName: String): Response<List<User>>

    @GET("users/{id}")
    fun getUserById(@Query("id") id: Long): Response<User>


    @GET("users/load_user_profile")
    suspend fun loadUserProfile(): Response<User>

    @Multipart
    @POST("users/upload_avatar")
    suspend fun uploadAvatar(
        @Part avatar: MultipartBody.Part
    ): Response<String>
}