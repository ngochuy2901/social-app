package com.facebook_mobile.data.model

class Reaction(
    val id: Long? = null,
    val userId: Long,
    val postId: Long,
    val type: ReactionType = ReactionType.LIKE,
    val createdAt: String? = null // hoặc LocalDateTime nếu parse được
)

enum class ReactionType {
    LIKE, LOVE, HAHA, SAD, ANGRY, CARE
}