package com.facebook_mobile.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.data.model.Comment

class CommentAdapter() : RecyclerView.Adapter<CommentAdapter.CommentViewHolder>() {
    private val commentList = mutableListOf<Comment>()

    class CommentViewHolder(commentView: View) : RecyclerView.ViewHolder(commentView) {
        val avataUser: ImageView = commentView.findViewById(R.id.avata_user)
        val textviewTitle: TextView = commentView.findViewById(R.id.title)
        val textviewContent: TextView = commentView.findViewById(R.id.content)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CommentAdapter.CommentViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_comment, parent, false)
        return CommentViewHolder(view)
    }

    override fun onBindViewHolder(holder: CommentAdapter.CommentViewHolder, position: Int) {
        val comment = commentList[position]
        holder.textviewContent.text = comment.content
        holder.textviewTitle.text = comment.userId.toString()
    }

    override fun getItemCount(): Int {
        return commentList.size
    }

    fun submitList(newList: List<Comment>) {
        commentList.clear()
        commentList.addAll(newList)
        notifyDataSetChanged()
    }
}