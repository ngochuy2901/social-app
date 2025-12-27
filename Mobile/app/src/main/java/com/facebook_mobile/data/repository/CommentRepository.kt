package com.facebook_mobile.data.repository

import com.facebook_mobile.data.model.Comment
import com.facebook_mobile.data.service.CommentService


class CommentRepository(private val commentService: CommentService) {
    suspend fun getCommentsByPostId(postId: Long): List<Comment>? {
        val response = commentService.getCommentsByPostId(postId)
        return if (response.isSuccessful) response.body() else null
    }

    suspend fun createNewComment(comment: Comment): Comment? {
        val response =  commentService.createComment(comment)
        return if(response.isSuccessful) response.body() else null
    }
}