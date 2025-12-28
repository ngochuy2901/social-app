package com.facebook_mobile.ui.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.facebook_mobile.R
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.service.RetrofitInstance

class SplashScreenActivity : AppCompatActivity() {
    private val SPLASH_DELAY: Long = 2000 // 2 giây\
    private lateinit var auth: Auth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        RetrofitInstance.init(this)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_screen)
        Handler(Looper.getMainLooper()).postDelayed({
            auth = Auth(this)
            val nextActivity = if (auth.isLoggedIn()) MainActivity::class.java else LoginActivity::class.java
            startActivity(Intent(this, nextActivity))
            finish()
        }, SPLASH_DELAY)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}