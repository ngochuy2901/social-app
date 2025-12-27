package com.facebook_mobile.ui.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.facebook_mobile.R
import com.facebook_mobile.data.authentication.Auth

class LoginActivity : AppCompatActivity() {
    lateinit var btnLogin: Button
    lateinit var usernameEditText: EditText
    lateinit var passwordEditText: EditText
    lateinit var textviewRegister: TextView
    lateinit var auth: Auth

    fun init() {
        btnLogin = findViewById<Button>(R.id.btnlogin)
        usernameEditText = findViewById<EditText>(R.id.username)
        passwordEditText = findViewById<EditText>(R.id.password)
        textviewRegister = findViewById<TextView>(R.id.textview_register)
        textviewRegister.setOnClickListener {
            startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
        }
        btnLogin.setOnClickListener {
            auth = Auth(this)
            auth.login(
                usernameEditText.text.toString(),
                passwordEditText.text.toString()
            ) { success ->
                if (success) {
                    Toast.makeText(this@LoginActivity, "Login OK", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                } else {
                    Toast.makeText(this@LoginActivity, "Login failed", Toast.LENGTH_SHORT).show()
                }
            }

        }
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        init()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}