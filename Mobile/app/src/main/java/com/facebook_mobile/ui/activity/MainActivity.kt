package com.facebook_mobile.ui.activity

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.widget.ViewPager2
import com.facebook_mobile.R
import com.facebook_mobile.adapter.HomeAdapter
import com.facebook_mobile.data.model.User
import com.facebook_mobile.data.repository.UserRepository
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.ui.fragment.MessageDialogFragment
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.google.firebase.FirebaseApp
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    lateinit var tabLayout: TabLayout
    lateinit var viewPager: ViewPager2
    lateinit var imgBtnMessage: ImageButton
    fun init() {
        FirebaseApp.initializeApp(this)
        tabLayout = findViewById<TabLayout>(R.id.tablayout)
        viewPager = findViewById<ViewPager2>(R.id.viewpager)
        imgBtnMessage = findViewById<ImageButton>(R.id.imgbtn_message)
        imgBtnMessage.setOnClickListener {
            val dialog = MessageDialogFragment()
            dialog.show(supportFragmentManager, "message")
        }
        fetchAdapter()
    }
    fun fetchAdapter() {
        val adapter = HomeAdapter(this)
        viewPager.adapter = adapter
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            when (position) {
                0 -> tab.setIcon(R.drawable.icon_home)
                1 -> tab.setIcon(R.drawable.icon_play)
                2 -> tab.setIcon(R.drawable.icon_group)
                3 -> tab.setIcon(R.drawable.icon_notification)
                4 -> tab.setIcon(R.drawable.icon_profile)
                else -> tab.setIcon(R.drawable.icon_notification)
            }
        }.attach()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        init()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)
        ) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}