package com.facebook_mobile.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.facebook_mobile.ui.fragment.HomeFragment
import com.facebook_mobile.ui.fragment.NotificationFragment
import com.facebook_mobile.ui.fragment.ProfileFragment
import com.facebook_mobile.ui.fragment.SuggestedFriendsFragment
import com.facebook_mobile.ui.fragment.VideoFragment

class HomeAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 5 // số lượng tab

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> HomeFragment()
            1 -> VideoFragment()
            2 -> SuggestedFriendsFragment()
            3 -> NotificationFragment()
            else -> ProfileFragment()
        }
    }

}