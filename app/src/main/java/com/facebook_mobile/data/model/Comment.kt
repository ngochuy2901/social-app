package com.facebook_mobile.data.model

import java.io.Serializable


data class Comment(
    val id: Long? = null,
    val userId: Long,
    val postId: Long?,
    val content: String,
    val createdAt: String? = null,  // hoặc Long nếu backend trả timestamp
    val updatedAt: String? = null
) : Serializable