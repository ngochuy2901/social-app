package com.facebook_mobile.data.service


import com.facebook_mobile.data.model.Comment
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path


interface CommentService {
    @GET("comment/{postid}")
    suspend fun getCommentsByPostId(@Path("postid") postId: Long): Response<List<Comment>>

    @POST("comment/addcomment")
    suspend fun createComment(@Body comment: Comment): Response<Comment>
}