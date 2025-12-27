package com.facebook_mobile.data.service

import android.content.Context
import com.facebook_mobile.data.authentication.AuthInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    //server máy ảo
//    private const val BASE_URL = "http://10.0.2.2:8080/api/"
    //server máy thật
//    private const val BASE_URL = "https://172.29.96.1:443/api/"
    private const val BASE_URL = "http://172.17.0.1:8080/api/"
    private lateinit var appContext: Context

    fun init(context: Context) {
        appContext = context.applicationContext
    }
    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient) // ✅ QUAN TRỌNG
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val okHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(appContext))
            .build()
    }


    val postService: PostService by lazy {
        retrofit.create(PostService::class.java)
    }

    val userService: UserService by lazy {
        retrofit.create(UserService::class.java)

    }

    val friendService: FriendService by lazy {
        retrofit.create(FriendService::class.java)
    }

    val commentService: CommentService by lazy {
        retrofit.create(CommentService::class.java)
    }

    val reactionService: ReactionService by lazy {
        retrofit.create(ReactionService::class.java)
    }

    val mediaService : MediaService by lazy {
        retrofit.create(MediaService::class.java)
    }
}