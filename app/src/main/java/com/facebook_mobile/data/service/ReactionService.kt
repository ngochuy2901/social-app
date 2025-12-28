package com.facebook_mobile.data.service

import com.facebook_mobile.data.model.Reaction
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ReactionService {
    @POST("reaction")
    suspend fun createReaction(@Body reaction: Reaction): Response<Reaction>

    @DELETE("reaction/{userId}/{postId}")
    suspend fun deleteReaction(@Path("userId") userId: Long, @Path("postId") postId: Long): Response<Unit>

    @GET("reaction/{userId}/{postId}")
    suspend fun getReactionByUserAndPost(@Path("userId") userId: Long, @Path("postId") postId: Long): Response<Reaction>

    @GET("reaction/countbypostid/{postId}")
    suspend fun countReactionsByPostId(@Path("postId") postId: Long): Response<Map<String, Long>>

}