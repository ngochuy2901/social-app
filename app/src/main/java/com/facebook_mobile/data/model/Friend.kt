package com.facebook_mobile.data.model

import java.time.LocalDateTime

data class Friend(
    val id: Long? = null,
    val userId: Long,
    val friendId: Long,
    val status: Status = Status.PENDING,
    val createdAt: String? = null // Backend trả ISO datetime (String)
) {
    enum class Status {
        PENDING, ACCEPTED, BLOCKED
    }
}