package com.facebook_mobile.ui.fragment

import android.media.Image
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.facebook_mobile.R
import com.facebook_mobile.adapter.CommentAdapter
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.model.Comment
import com.facebook_mobile.data.model.Post
import com.facebook_mobile.data.repository.CommentRepository
import com.facebook_mobile.data.service.RetrofitInstance
import kotlinx.coroutines.launch

class PostDialogFragment : DialogFragment() {
    lateinit var btnBack : ImageButton
//    lateinit var textviewTitle : TextView
    lateinit var textviewContent : TextView
    lateinit var auth: Auth
    lateinit var commentRepository: CommentRepository
    lateinit var commentAdapter: CommentAdapter
    lateinit var recycleview_list_comment: RecyclerView
    lateinit var postImageView : ImageView
    lateinit var edittextCommentContent: EditText
    lateinit var btnComment: ImageButton
    lateinit var post : Post

    fun init(view: View) {
        btnBack = view.findViewById<ImageButton>(R.id.btn_cancel)
        recycleview_list_comment = view.findViewById<RecyclerView>(R.id.recycleview_list_comment)
        edittextCommentContent = view.findViewById<EditText>(R.id.edittext_comment_content)
//        textviewTitle = view.findViewById<TextView>(R.id.title)
        textviewContent = view.findViewById<TextView>(R.id.content)
        btnComment = view.findViewById<ImageButton>(R.id.btn_comment)
        commentRepository = CommentRepository(RetrofitInstance.commentService)
        auth = Auth(requireContext())
        commentAdapter = CommentAdapter()
        post = arguments?.getSerializable("post") as Post
        postImageView = view.findViewById<ImageView>(R.id.imageview_post)
        Glide.with(requireContext())
            .load(post.mediaUrls?.firstOrNull())
            .into(postImageView)

        textviewContent.text = post.content
        btnComment.setOnClickListener {
            submidComment()
        }
        btnBack.setOnClickListener {
            dismiss()
        }
        fetchComment()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_post_dialog, container, false)
        init(view)
        return view
    }
    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    }

    fun submidComment() {
        val content = edittextCommentContent.text.toString()
//        val postId = arguments?.getLong("postId")
        val postId = post.id
        if (content.isEmpty()) {
            Toast.makeText(requireContext(), "Nội dung bình luận không được để trống", Toast.LENGTH_SHORT).show()
            return
        } else {
            lifecycleScope.launch {
                val newComment = Comment(content=content, postId = postId, userId = auth.getUserId())
                val result = commentRepository.createNewComment(newComment)
                if(result != null) {
                    Toast.makeText(requireContext(), "Đã đăng bình luận", Toast.LENGTH_SHORT).show()
                    edittextCommentContent.setText("")
                    fetchComment()
                }
            }
        }
    }
    fun fetchComment() {
        recycleview_list_comment.layoutManager = LinearLayoutManager(requireContext())
        recycleview_list_comment.adapter = commentAdapter
        lifecycleScope.launch {
            val postId = arguments?.getLong("postId")
            val listComments = commentRepository.getCommentsByPostId(postId!!)
            if(!listComments.isNullOrEmpty()) {
                commentAdapter.submitList(listComments)
            } else {

            }
        }
    }
}