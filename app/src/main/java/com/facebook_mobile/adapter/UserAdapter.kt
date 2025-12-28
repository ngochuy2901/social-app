package com.facebook_mobile.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.ui.activity.ChatActivity
import com.facebook_mobile.data.model.User
import kotlin.jvm.java

class UserAdapter() : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {
    private val userList = mutableListOf<User>()

    class UserViewHolder(messageView: View) : RecyclerView.ViewHolder(messageView) {
        val userFullname: TextView = messageView.findViewById(R.id.user_fullname)
        val lastestMessage: TextView = messageView.findViewById(R.id.lastest_message)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val view:View = LayoutInflater.from(parent.context).inflate(R.layout.item_message, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserAdapter.UserViewHolder, position: Int) {
        val user = userList[position]
        holder.userFullname.text = user.fullName
        holder.lastestMessage.text = "message"
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ChatActivity::class.java)
            intent.putExtra("user", user)
            holder.itemView.context.startActivity(intent)
        }
    }



    override fun getItemCount(): Int {
        return userList.size
    }

    fun submitListUser(newList: List<User>) {
        userList.clear()
        userList.addAll(newList)
        notifyDataSetChanged()
    }
}