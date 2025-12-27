package com.facebook_mobile.ui.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import com.facebook_mobile.R
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.model.Post
import com.facebook_mobile.data.repository.MediaRepository
import com.facebook_mobile.data.repository.PostRepository
import kotlinx.coroutines.launch
import java.io.File

class CreatePostDialogFragment : DialogFragment() {
    lateinit var auth: Auth
    lateinit var btnPost: Button
    lateinit var btnCancel: Button
    lateinit var content: EditText
    lateinit var textviewFilePicker : TextView
    private lateinit var postRepository: PostRepository
    private lateinit var mediaRepository : MediaRepository
    private val PICK_FILE_REQUEST_CODE = 1001
    private var selectedFilePath: String? = null
    fun init(view: View) {
        auth = Auth(view.context)
        postRepository = PostRepository(RetrofitInstance.postService)
        mediaRepository = MediaRepository(RetrofitInstance.mediaService)
        btnPost = view.findViewById<Button>(R.id.btn_post)
        btnCancel = view.findViewById<Button>(R.id.btn_cancel)
        textviewFilePicker = view.findViewById<TextView>(R.id.textview_file_picker)
        content = view.findViewById<EditText>(R.id.edittext_post_content)
        textviewFilePicker.setOnClickListener {
            openFilePicker()
        }
        btnCancel.setOnClickListener {
            dismiss()
        }
        btnPost.setOnClickListener {
            createPost()
        }
    }
    //tạo bài đăng mới
    private fun createPost() {
        lifecycleScope.launch {
            val userId = auth.getUserId()
            val mediaUrls = mutableListOf<String>()
            // nếu có chọn file thì upload
            selectedFilePath?.let {
                mediaUrls.add("http://10.0.2.2:8080/api/media/image/" + mediaRepository.uploadFile(it)!!)
            }
            val newPost : Post = Post(userId = userId, content = content.text.toString(), mediaUrls = mediaUrls)
            val result = postRepository.createPost(newPost)
            result.onSuccess { post ->
                Toast.makeText(requireContext(), "Đăng bài thành công!", Toast.LENGTH_SHORT).show()
                dismiss()
            }.onFailure { error ->
                Toast.makeText(
                    requireContext(),
                    "Đăng bài không thành công: ${error.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_create_post_dialog, container, false)
        init(view)
        return view
    }
    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_FILE_REQUEST_CODE && resultCode == AppCompatActivity.RESULT_OK) {
            data?.data?.let { uri ->
                val path = getFilePathFromUri(uri)
                selectedFilePath = path
                textviewFilePicker.text = File(path).name // hiện tên file đã chọn
            }
        }
    }
    //dialog chọn file
    private fun openFilePicker() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "*/*" // chọn tất cả file, đổi thành "image/*" nếu chỉ ảnh
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        startActivityForResult(Intent.createChooser(intent, "Chọn file"), PICK_FILE_REQUEST_CODE)
    }
    private fun getFilePathFromUri(uri: Uri): String {
        // Lấy tên file gốc từ content resolver
        val fileName = getFileNameFromUri(uri)
        val file = File(requireContext().cacheDir, fileName)

        requireContext().contentResolver.openInputStream(uri)?.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        return file.absolutePath
    }
    private fun getFileNameFromUri(uri: Uri): String {
        var name = "temp_file"
        val cursor = requireContext().contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            if (it.moveToFirst()) {
                val index = it.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME)
                if (index >= 0) {
                    name = it.getString(index)
                }
            }
        }
        return name
    }
    private fun uploadFile(filePath: String) {
        lifecycleScope.launch {
            try {
                val result = mediaRepository.uploadFile(filePath)
                if (result != null) {
                    Toast.makeText(requireContext(), "Upload thành công: $result", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Upload thất bại", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                Toast.makeText(requireContext(), "Lỗi: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}