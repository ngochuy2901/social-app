package com.facebook_mobile.data.authentication

import android.content.Context
import android.util.Base64
import com.facebook_mobile.data.model.AuthResponse
import com.facebook_mobile.data.model.LoginRequest
import com.facebook_mobile.data.model.User
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.service.UserService
import org.json.JSONObject
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class Auth(private val context: Context) {

    fun registerNewUser(user: User, onResult: (Boolean) -> Unit) {
        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8080/") // localhost cho emulator
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(UserService::class.java)
        api.register(user).enqueue(object : Callback<User> {
            override fun onResponse(call: Call<User>, response: Response<User>) {
                if (response.isSuccessful) {
                    onResult(true)
                } else {
                    onResult(false)
                }
            }

            override fun onFailure(call: Call<User>, t: Throwable) {
                onResult(false)
            }
        })
    }


//    fun login(username: String, password: String, onResult: (Boolean) -> Unit) {
//        val retrofit = Retrofit.Builder()
//            .baseUrl("http://10.0.2.2:8080/") // localhost cho emulator
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//
//        val api = retrofit.create(UserService::class.java)
//
//        val request = LoginRequest(username, password)
//
//        api.login(request).enqueue(object : Callback<AuthResponse> {
//            override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
//                if (response.isSuccessful) {
//                    val token = response.body()?.token
//                    // 👉 Lưu token vào SharedPreferences
//                    context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
//                        .edit()
//                        .putString("TOKEN", token)
//                        .apply()
//                    onResult(true)
//                } else {
//                    onResult(false)
//                }
//            }
//
//            override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
//                onResult(false)
//            }
//        })
//    }
fun login(username: String, password: String, onResult: (Boolean) -> Unit) {
    val api = RetrofitInstance.userService   // 👈 DÙNG CHUNG

    val request = LoginRequest(username, password)

    api.login(request).enqueue(object : Callback<AuthResponse> {
        override fun onResponse(call: Call<AuthResponse>, response: Response<AuthResponse>) {
            if (response.isSuccessful) {
                val token = response.body()?.token
                context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
                    .edit()
                    .putString("TOKEN", token)
                    .apply()
                onResult(true)
            } else {
                onResult(false)
            }
        }

        override fun onFailure(call: Call<AuthResponse>, t: Throwable) {
            onResult(false)
        }
    })
}


    fun logout() {
        context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
            .edit()
            .remove("TOKEN")
            .apply()
    }

    fun getToken(): String {
        return context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
            .getString("TOKEN", null) ?: ""
    }

    fun getUserInfo() {
        val token = context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
            .getString("TOKEN", null) ?: ""
    }

    fun getUserId(): Long {
        val token = getToken()
        if (token.isEmpty()) return -1

        val payload = getPayloadFromToken(token)
        return payload?.optLong("userId", -1) ?: -1
    }

    fun getUserFullName() : String {
        val token = getToken()
        if (token.isEmpty()) return ""

        val payload = getPayloadFromToken(token)
        return payload?.optString("fullname", "") ?: ""
    }



    fun isLoggedIn(): Boolean {
        val token = context.getSharedPreferences("APP_PREFS", Context.MODE_PRIVATE)
            .getString("TOKEN", null)

        return token != null
    }

    //lấy thông tin từ token
    fun getPayloadFromToken(token: String): JSONObject? {
        return try {
            val parts = token.split(".")
            if (parts.size != 3) null // không phải JWT chuẩn
            else {
                // decode payload (phần giữa token)
                val payload = String(Base64.decode(parts[1], Base64.URL_SAFE))
                JSONObject(payload)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}