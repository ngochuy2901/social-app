package com.facebook_mobile.data.repository

import com.facebook_mobile.data.service.PostService
import com.facebook_mobile.data.model.Post

class PostRepository(private val postService : PostService) {
    //lấy danh sách bài đăng
    suspend fun getAllPosts(): List<Post>? {
        val response = postService.getAllPosts()
        return if (response.isSuccessful) response.body() else null
    }
    //lấy danh sách bài đăng của người dùng
    suspend fun getPostByUserId(userId: Long): List<Post>? {
        val response = postService.getPostByUserId(userId)
        return if (response.isSuccessful) response.body() else null
    }
    //đăng bài
    suspend fun createPost(post: Post): Result<Post> {
        return try {
            val response = postService.createPost(post)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                // Lấy lỗi từ server (nếu có)
                val errorMessage = response.errorBody()?.string() ?: "Unknown error"
                Result.failure(Exception("Error ${response.code()}: $errorMessage"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deletePostById(postId: Long): Result<Boolean> {
        return try {
            val response = postService.deletePostById(postId)
            if (response.isSuccessful) {
                Result.success(true)
            } else {
                // Lấy lỗi từ server (nếu có)
                val errorMessage = response.errorBody()?.string() ?: "Unknown error"
                Result.failure(Exception("Error ${response.code()}: $errorMessage"))
            }
        }
        catch (e: Exception) {
            return Result.failure(e)
        }
    }
}