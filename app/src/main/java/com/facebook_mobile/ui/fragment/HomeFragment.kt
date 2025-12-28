package com.facebook_mobile.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.facebook_mobile.R
import com.facebook_mobile.adapter.PostAdapter
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.repository.PostRepository
import com.facebook_mobile.data.repository.ReactionRepository
import kotlinx.coroutines.launch


class HomeFragment : Fragment() {
    lateinit var btnNewPost: Button

    //    lateinit var storyView: RecyclerView
    lateinit var postView: RecyclerView
    lateinit var postAdapter: PostAdapter
    lateinit var postRepository: PostRepository
    lateinit var reactionRepository: ReactionRepository
    lateinit var auth: Auth
    private lateinit var swipeRefresh: SwipeRefreshLayout
//    fun fetchStoryView() {
//        storyView.layoutManager = LinearLayoutManager(requireContext())
//        storyView.layoutManager =
//            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
//        val storyList = listOf(
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//            Story(
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t1.6435-9/68693257_908061466239105_3414876321786888192_n.jpg?_nc_cat=111&ccb=1-7&_nc_sid=6ee11a&_nc_ohc=rSwhIThYqBkQ7kNvwFGlilD&_nc_oc=AdkXuTuG4oOLPjAbFCGhupp-o7-eDv4NeZbBSATp8PkB0-0IVmX7yFFPafn244_zBKw&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=Uevt5y1j8WPcgdPUjE5yYg&oh=00_AfW4jzHkjkm2iTg1N4npbHp5Wk_RM_wADfNSF_XnP8vSGA&oe=68CD46F8",
//                "https://scontent.fhan9-1.fna.fbcdn.net/v/t39.30808-6/509656666_2514779892233913_3067380109593202096_n.jpg?_nc_cat=106&ccb=1-7&_nc_sid=a5f93a&_nc_ohc=yotNs_OL0t8Q7kNvwGyiuQG&_nc_oc=Adkl3_N8P0ahDTey6y6wZnMfN7XbcKV9w7YG8TflEuPGEGboaqHeSNxuEpYE3A6EbKQ&_nc_zt=23&_nc_ht=scontent.fhan9-1.fna&_nc_gid=2ud2lcW6fMYbOGlEo7JPZA&oh=00_AfXT48U2fgPnEbVo4PGoO7MsNlI67BmECeZNmBDp5XdkQQ&oe=68ABBA51"
//            ),
//
//            )
//        storyView.adapter = StoryAdapter(storyList)
//    }

    fun fetchPostView() {
        postView.layoutManager = LinearLayoutManager(requireContext())
        postAdapter = PostAdapter(
            //đếm số lượt thích và callback lại adapter
            onLoadReactionCount = { postId, callback ->
                lifecycleScope.launch {
                    val checkReactionExist =
                        reactionRepository.getReactionByUserAndPost(auth.getUserId(), postId)
                    val count = reactionRepository.countReactionsByPostId(postId)
                    if (checkReactionExist == null) {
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
                        val result =
                            reactionRepository.deleteReaction(reaction.userId, reaction.postId)
                        if (result) {
                            Toast.makeText(requireContext(), "Bỏ thích", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            onDeleteClick = { post ->
                lifecycleScope.launch {
                    val result = postRepository.deletePostById(post.id!!)
                    if (result.isSuccess) {
                        Toast.makeText(requireContext(), "Xóa thành công", Toast.LENGTH_SHORT)
                            .show()
                        postAdapter.removePost(post)
                    }
                }
            }
        )
        postView.adapter = postAdapter
        lifecycleScope.launch {
            val posts = postRepository.getAllPosts()
            if (!posts.isNullOrEmpty()) {
                postAdapter.submitList(posts)
            } else {
                Toast.makeText(requireContext(), "Không tìm thấy bài đăng", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    fun init(view: View) {
        auth = Auth(view.context)
        reactionRepository = ReactionRepository(RetrofitInstance.reactionService)
        postRepository = PostRepository(RetrofitInstance.postService)
        btnNewPost = view.findViewById<Button>(R.id.btn_new_post)
        swipeRefresh = view.findViewById<SwipeRefreshLayout>(R.id.swipe_refresh)
        swipeRefresh.setOnRefreshListener {
            fetchPostView()
            swipeRefresh.isRefreshing = false
        }
//        storyView = view.findViewById<RecyclerView>(R.id.recycleview_story)
//        fetchStoryView()
        //đổ dữ liệu cho bài post
        postView = view.findViewById<RecyclerView>(R.id.recycleview_post)
        fetchPostView()

        btnNewPost = view.findViewById<Button>(R.id.btn_new_post)
        btnNewPost.setOnClickListener {
            val dialog = CreatePostDialogFragment()
            dialog.show(parentFragmentManager, "createPostDialog")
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
        val view: View = inflater.inflate(R.layout.fragment_home, container, false)
        init(view)
        return view
    }

}