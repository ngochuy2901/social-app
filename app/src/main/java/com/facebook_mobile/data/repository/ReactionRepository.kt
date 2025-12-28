package com.facebook_mobile.data.repository

import com.facebook_mobile.data.model.Reaction
import com.facebook_mobile.data.service.ReactionService
import okhttp3.Response

class ReactionRepository(private val reactionService: ReactionService) {
    suspend fun createReaction(reaction: Reaction): Reaction? {
        val response = reactionService.createReaction(reaction)
        return if (response.isSuccessful) response.body() else null
    }

    //    fun countReactionsByPostId(postId: Long): Long? {
//        val response = reactionService.countReactionsByPostId(postId)
//        return if (response.isSuccessful) response.body() else null
//    }
    suspend fun countReactionsByPostId(postId: Long): Long? {
        val response = reactionService.countReactionsByPostId(postId)
        return if (response.isSuccessful) response.body()?.get("numberOfReactions") else null
    }

    suspend fun getReactionByUserAndPost(userId: Long, postId: Long) : Reaction? {
        val reactionExists = reactionService.getReactionByUserAndPost(userId, postId)
        return if(reactionExists.isSuccessful) reactionExists.body() else null
    }

    suspend fun deleteReaction(userId: Long, postId: Long): Boolean {
        val response = reactionService.deleteReaction(userId, postId)
        return response.isSuccessful
    }
}