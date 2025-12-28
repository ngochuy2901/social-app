package com.facebook_mobile.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.model.Friend
import com.facebook_mobile.data.model.User

class SuggestedFriendAdapter(private val listener: (Friend) -> Unit) :
    RecyclerView.Adapter<SuggestedFriendAdapter.SuggestedFriendViewHolder>() {
    private val userList = mutableListOf<User>()

    class SuggestedFriendViewHolder(suggestedFriendView: View) :
        RecyclerView.ViewHolder(suggestedFriendView) {
        val avata: ImageView = suggestedFriendView.findViewById(R.id.user_avatar)
        val fullname: TextView = suggestedFriendView.findViewById(R.id.user_fullname)
        val btnAddFriend: Button = suggestedFriendView.findViewById(R.id.btn_add_friend)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SuggestedFriendAdapter.SuggestedFriendViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_suggested_friends, parent, false)
        return SuggestedFriendViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: SuggestedFriendAdapter.SuggestedFriendViewHolder,
        position: Int
    ) {
        val user = userList[position]
        holder.fullname.text = user.fullName

        holder.itemView.setOnClickListener {
            val auth = Auth(holder.itemView.context)
            val friend = Friend(
                userId = auth.getUserId(),
                friendId = user.id!!,
                status = Friend.Status.PENDING
            )
            listener(friend)
        }
    }


    override fun getItemCount(): Int {
        return userList.size
    }

    fun submitList(newList: List<User>) {
        userList.clear()
        userList.addAll(newList)
        notifyDataSetChanged()
    }
}