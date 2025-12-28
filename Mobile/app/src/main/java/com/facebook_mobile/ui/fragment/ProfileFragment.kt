package com.facebook_mobile.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.bumptech.glide.Glide
import com.facebook_mobile.R
import com.facebook_mobile.ui.activity.LoginActivity
import com.facebook_mobile.adapter.PostAdapter
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.repository.PostRepository
import com.facebook_mobile.data.repository.ReactionRepository
import com.facebook_mobile.data.repository.UserRepository
import com.facebook_mobile.data.utils.Constants
import com.facebook_mobile.ui.activity.UploadUserAvatarActivity
import kotlinx.coroutines.launch


class ProfileFragment : Fragment() {
    lateinit var profileContainer : SwipeRefreshLayout
    lateinit var textviewPhoneNumber: TextView
    lateinit var textviewEmail: TextView
    lateinit var textviewBirthday: TextView
    lateinit var avataUser: ImageView
    lateinit var btnLogout: Button
    lateinit var auth: Auth
    lateinit var fullname: TextView
    lateinit var listPostView: RecyclerView
    lateinit var userRepository: UserRepository
//    lateinit var postAdapter: PostAdapter
    lateinit var postRepository: PostRepository
    lateinit var reactionRepository : ReactionRepository

    fun init(view: View) {
        auth = Auth(view.context)
        userRepository = UserRepository(RetrofitInstance.userService)
        reactionRepository = ReactionRepository(RetrofitInstance.reactionService)
        textviewPhoneNumber = view.findViewById<TextView>(R.id.textview_phone_number)
        textviewEmail = view.findViewById<TextView>(R.id.textview_email)
        textviewBirthday = view.findViewById<TextView>(R.id.textview_birthday)
        avataUser = view.findViewById<ImageView>(R.id.avata_user)
        // Khởi tạo postRepository
        postRepository = PostRepository(RetrofitInstance.postService)
        fullname = view.findViewById<TextView>(R.id.fullname)
        listPostView = view.findViewById<RecyclerView>(R.id.list_post)
        profileContainer = view.findViewById<SwipeRefreshLayout>(R.id.profile_container)
//        fetchPostView()
        loadUserProfile()

        //nut đăng xuất
        btnLogout = view.findViewById<Button>(R.id.btn_logout)
        btnLogout.setOnClickListener {
            auth.logout()
            startActivity(Intent(view.context, LoginActivity::class.java))
        }
        //click để cập nhật avata
        avataUser.setOnClickListener {
            updateUserAvatar()
        }

        profileContainer.setOnRefreshListener {
            loadUserProfile()
            profileContainer.isRefreshing = false
        }
    }

    fun loadUserProfile() {
        lifecycleScope.launch {
            val user = userRepository.loadUserProfile()
            if (user != null) {
                fullname.text = user?.fullName.toString()
                textviewEmail.text = user?.email.toString()
                textviewPhoneNumber.text = user?.phoneNumber.toString()
                textviewBirthday.text = user?.dateOfBirth?.toString().orEmpty()
                Glide.with(requireContext())
                    .load(Constants.BASE_IMAGE_URL + user.profilePictureUrl)
                    .placeholder(R.drawable.icon_profile)
                    .centerCrop()
                    .into(avataUser)
                System.out.print("User avatar url:" + Constants.BASE_IMAGE_URL + user?.profilePictureUrl)
                Log.d("User avatar url:", Constants.BASE_IMAGE_URL + user?.profilePictureUrl)
            } else {
                Toast.makeText(requireContext(), "Unauthorized", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun fetchPostView() {
        listPostView.layoutManager = LinearLayoutManager(requireContext())
        val postAdapter = PostAdapter(
            //đếm số lượt thích và callback lại adapter
            onLoadReactionCount = { postId, callback ->
                lifecycleScope.launch {
                    val checkReactionExist = reactionRepository.getReactionByUserAndPost(auth.getUserId(), postId)
                    val count = reactionRepository.countReactionsByPostId(postId)
                    if(checkReactionExist==null) {
                        callback(Pair(count!!, false))
                    } else {
                        callback(Pair(count!!, true))
                    }
                }
            },
            onReactionClick = { reaction ->
                lifecycleScope.launch {
                    val checkReactionExists = reactionRepository.getReactionByUserAndPost(
                        reaction.userId,
                        reaction.postId
                    )
                    if (checkReactionExists == null) {
                        val result = reactionRepository.createReaction(reaction)
                        if (result != null) {
                            Toast.makeText(requireContext(), "Đã thích", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(requireContext(), "Lỗi", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        val result = reactionRepository.deleteReaction(reaction.userId, reaction.postId)
                        if (result) {
                            Toast.makeText(requireContext(), "Bỏ thích", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        )
        listPostView.adapter = postAdapter
        lifecycleScope.launch {
            val posts = postRepository.getPostByUserId(auth.getUserId())
            if (!posts.isNullOrEmpty()) {
                postAdapter.submitList(posts)
            } else {
                Toast.makeText(requireContext(), "Không tìm thấy bài đăng", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    //cap nhat avata
    fun updateUserAvatar() {
        startActivity(Intent(requireContext(), UploadUserAvatarActivity::class.java))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view:View = inflater.inflate(R.layout.fragment_profile, container, false)
        init(view)
        return view
    }
}