package com.facebook_mobile.adapter

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.facebook_mobile.R
import com.facebook_mobile.ui.activity.MainActivity
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.model.Post
import com.facebook_mobile.data.model.Reaction
import com.facebook_mobile.ui.fragment.PostDialogFragment

class PostAdapter(
    private val onReactionClick: (Reaction) -> Unit,
    private val onLoadReactionCount: (postId: Long, (Pair<Long, Boolean>) -> Unit) -> Unit,
    private val onDeleteClick: ((Post) -> Unit)? = null
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private val postList = mutableListOf<Post>()

    class PostViewHolder(postView: View) : RecyclerView.ViewHolder(postView) {
        val content: TextView = postView.findViewById(R.id.content)
        val textviewReaction: TextView = postView.findViewById(R.id.textview_reaction)
        val textViewNumberOfReaction: TextView = postView.findViewById(R.id.textview_number_of_reaction)
        val textviewUserFullName = postView.findViewById<TextView>(R.id.user_fullname)
        val textviewComment: TextView = postView.findViewById(R.id.textview_comment)
        val imageViewPost : ImageView = postView.findViewById(R.id.post_image)
        val imageButtonMenu : ImageView = postView.findViewById(R.id.imagebutton_menu)
        val auth = Auth(postView.context)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
//        val user: User = RetrofitInstance.userService.getUserById(post.userId)
//        holder.textviewUserFullName.text = user.fullName
        if(holder.auth.getUserId() != post.userId) {
            holder.imageButtonMenu.visibility = View.INVISIBLE
        }
        holder.content.text = post.content
        //load ảnh
        Glide.with(holder.itemView.context)
            .load(post.mediaUrls?.firstOrNull())
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.imageViewPost)
        onLoadReactionCount(post.id!!) { countReactions ->
            holder.textViewNumberOfReaction.text = countReactions.first.toString()
        }
        //thích
        holder.textviewReaction.setOnClickListener {
            val reaction = Reaction(userId = holder.auth.getUserId(), postId = post.id!!)
            //cần bắn sự kiện ra ngoài
            onReactionClick(reaction)
            onLoadReactionCount(post.id!!) { result ->
                holder.textViewNumberOfReaction.text = result.first.toString()
                if (result.second) {
                    holder.textviewReaction.setTextColor(Color.parseColor("#2196F3"))
                } else {
                    holder.textviewReaction.setTextColor(Color.parseColor("#000000"))
                }
            }
        }
        //click vào bình luận
        holder.textviewComment.setOnClickListener {
            val dialog = PostDialogFragment()
            val args = Bundle()
            args.putLong("postId", post.id!!)  // <-- Truyền postId
            args.putSerializable("post", post)
            dialog.arguments = args
            dialog.show((it.context as MainActivity).supportFragmentManager, "message")
        }
        //click vào menu
        holder.imageButtonMenu.setOnClickListener { view ->
            val popup = PopupMenu(view.context, view)
            popup.menuInflater.inflate(R.menu.post_menu_options, popup.menu)

            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.action_edit -> {

                        true
                    }
                    R.id.action_delete -> {
                        onDeleteClick?.invoke(post)
                        true
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    fun removePost(post: Post) {
        val index = postList.indexOf(post)
        if (index != -1) {
            postList.removeAt(index)
            notifyItemRemoved(index)
        }
    }

    override fun getItemCount(): Int = postList.size

    // Hàm để cập nhật dữ liệu mới
    fun submitList(newList: List<Post>) {
        postList.clear()
        postList.addAll(newList)
        notifyDataSetChanged()
    }
}