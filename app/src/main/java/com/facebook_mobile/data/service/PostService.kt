package com.facebook_mobile.data.service

import com.facebook_mobile.data.model.Post
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PostService {
    @GET("posts")
    suspend fun getAllPosts(): Response<List<Post>>
    @POST("posts")
    suspend fun createPost(@Body post: Post): Response<Post>

    @GET("posts/findbyuserid/{userId}")
    suspend fun getPostByUserId(@Path("userId") userId: Long): Response<List<Post>>

    @DELETE("posts/{postId}")
    suspend fun deletePostById(@Path("postId") postId: Long): Response<Void>
}