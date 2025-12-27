package com.facebook_mobile.ui.activity

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.adapter.ImageAdapter
import com.facebook_mobile.data.service.RetrofitInstance
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

class UploadUserAvatarActivity : AppCompatActivity() {
    private lateinit var rvImages : RecyclerView;
    private lateinit var imageAdapter: ImageAdapter
    private lateinit var imgBtnBack : ImageButton
    private lateinit var tvCalcel : TextView
    private val REQUEST_PERMISSION = 101


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_upload_user_avatar)
        init()
        onClickSetup()
        checkPermission()
//        imageSetup()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun init() {
        rvImages = findViewById<RecyclerView>(R.id.rvImages)
        imgBtnBack = findViewById<ImageButton>(R.id.img_btn_back)
        tvCalcel = findViewById<TextView>(R.id.tv_cancel)
        rvImages.layoutManager = GridLayoutManager(this, 3)
    }

    private fun onClickSetup() {
        tvCalcel.setOnClickListener {
            this.finish()
        }
        imgBtnBack.setOnClickListener {
            this.finish()
        }
    }

    fun imageSetup() {
        val images = getAllImages(this)

        imageAdapter = ImageAdapter(this, images) { imageUri ->
            uploadAvatar(imageUri)
        }

        rvImages.adapter = imageAdapter
    }

    fun uploadAvatar(imageUri: String) {
        val file = uriToFile(imageUri)

        val requestBody = file
            .asRequestBody("image/*".toMediaTypeOrNull())

        val multipart = MultipartBody.Part.createFormData(
            "avatar",
            file.name,
            requestBody
        )

        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.userService.uploadAvatar(multipart)
                if (response.isSuccessful) {
                    Toast.makeText(this@UploadUserAvatarActivity,
                        "Upload thành công", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }



    private fun checkPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(Manifest.permission.READ_MEDIA_IMAGES)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.READ_MEDIA_IMAGES),
                    REQUEST_PERMISSION
                )
            } else {
                imageSetup() // ✅ có quyền → load
            }
        } else {
            if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(
                    arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE),
                    REQUEST_PERMISSION
                )
            } else {
                imageSetup()
            }
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_PERMISSION && grantResults.isNotEmpty()
            && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            imageSetup()
        }
    }

    fun uriToFile(uriString: String): File {
        val uri = Uri.parse(uriString)
        val inputStream = contentResolver.openInputStream(uri)!!

        val file = File(cacheDir, "avatar_${System.currentTimeMillis()}.jpg")
        file.outputStream().use { output ->
            inputStream.copyTo(output)
        }
        return file
    }


    fun getAllImages(context: Context): List<String> {
        val imageList = mutableListOf<String>()

        val projection = arrayOf(MediaStore.Images.Media._ID)
        val cursor = context.contentResolver.query(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
            projection,
            null,
            null,
            MediaStore.Images.Media.DATE_ADDED + " DESC"
        )

        cursor?.use {
            val idColumn = it.getColumnIndexOrThrow(MediaStore.Images.Media._ID)
            while (it.moveToNext()) {
                val id = it.getLong(idColumn)
                val uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                    .buildUpon()
                    .appendPath(id.toString())
                    .build()

                imageList.add(uri.toString())
            }
        }
        return imageList
    }


}