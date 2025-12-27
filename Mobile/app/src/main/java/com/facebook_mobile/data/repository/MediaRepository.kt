package com.facebook_mobile.data.repository

import com.facebook_mobile.data.service.MediaService
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody

import java.io.File

class MediaRepository(private val mediaService: MediaService) {
    suspend fun uploadFile(filePath: String): String? {
        val file = File(filePath)
        if (!file.exists()) {
            throw IllegalArgumentException("File does not exist: $filePath")
        }
        val requestFile = file.asRequestBody("image/jpeg".toMediaTypeOrNull())
        val filePart = MultipartBody.Part.createFormData("file", file.name, requestFile)
        val response = mediaService.uploadMedia(filePart)
        return if (response.isSuccessful) response.body()?.string() else null
    }
}