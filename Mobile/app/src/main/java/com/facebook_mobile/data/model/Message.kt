package com.facebook_mobile.data.model

class Message (
    val senderId: Long = 0,
    val receiverId: Long = 0,
    val content: String = "",
    val mediaUrl: String = "",
    val isRead: Boolean = false,
)

