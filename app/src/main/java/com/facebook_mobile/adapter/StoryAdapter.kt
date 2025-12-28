package com.facebook_mobile.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.data.model.Story

class StoryAdapter(private val storyList: List<Story>) : RecyclerView.Adapter<StoryAdapter.StoryViewHolder> () {



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }


    override fun onBindViewHolder(
        holder: StoryViewHolder,
        position: Int
    ) {
//        set cái ảnh từ url vào image view chỗ này
    }

    override fun getItemCount(): Int {
        return storyList.size
    }

    class StoryViewHolder(storyView: View) : RecyclerView.ViewHolder(storyView) {
        val storyImage: ImageView = storyView.findViewById<ImageView>(R.id.story_image)
        val userAvata: ImageView = storyView.findViewById<ImageView>(R.id.user_avata)
    }
}