package com.facebook_mobile.data.model

import java.io.Serializable

data class User(
    val id: Long? = null,
    val fullName: String,
    val username: String,
    val password: String,
    val email: String,
    val phoneNumber: String?,
    val gender: String?,
    val dateOfBirth: String?,     // ISO-8601 (ví dụ "2000-05-10")
    val profilePictureUrl: String?
) : Serializable
