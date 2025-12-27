package com.facebook_mobile.data.model

import java.io.Serializable

class Post (
    val id: Long? = null,              // server generate
    val userId: Long? = null,            // lấy từ token backend
    val content: String,
    val mediaUrls: List<String>? = emptyList(),
    val postType: String = "TEXT",     // mặc định TEXT
    val privacy: String = "PUBLIC",    // mặc định PUBLIC
    val createdAt: String? = null,     // server generate
    val updatedAt: String? = null      // server generate
) : Serializable {
    enum class PostType {
        TEXT,
        IMAGE,
        VIDEO
    }

    enum class Privacy {
        PUBLIC,
        FRIENDS,
        ONLY_ME
    }
}