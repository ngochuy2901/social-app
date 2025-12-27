package com.facebook_mobile.ui.activity

import android.os.Bundle
import android.util.Log
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.adapter.MessageAdapter
import com.facebook_mobile.data.authentication.Auth
import com.facebook_mobile.data.model.Message
import com.facebook_mobile.data.model.User
import com.facebook_mobile.data.repository.FirebaseChatRepository

class ChatActivity : AppCompatActivity() {
    lateinit var btnBack: ImageButton
    lateinit var btnSend: ImageButton
    lateinit var edittextInputMessage: EditText
    lateinit var user: User
    lateinit var firebaseChatRepository: FirebaseChatRepository
    lateinit var textviewFullName: TextView
    private val messages = mutableListOf<Message>()
    private lateinit var recyclerView: RecyclerView
    private lateinit var messageAdapter: MessageAdapter
    lateinit var auth:Auth
    fun init() {
        auth = Auth(this)
        btnBack = findViewById(R.id.img_btn_back)
        btnSend = findViewById(R.id.img_btn_send)
        edittextInputMessage = findViewById(R.id.edit_text_input_message)
        recyclerView = findViewById(R.id.message)
        user = intent.getSerializableExtra("user") as User
        textviewFullName = findViewById(R.id.fullname)
        textviewFullName.text = user.fullName.toString()
        firebaseChatRepository = FirebaseChatRepository()
//        messageAdapter = MessageAdapter(user.id!!, messages)
        fetchMessages()
        listenMessage()
        btnBack.setOnClickListener {
            finish()
        }
        btnSend.setOnClickListener {
            Log.d("ChatActivity", "Setting onClickListener for send button")
            sendMessage()
        }
    }

    fun fetchMessages() {
        // Khởi tạo adapter với currentUserId
        messageAdapter = MessageAdapter(auth.getUserId(), messages)
        recyclerView.adapter = messageAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }


    fun sendMessage() {
        val message = Message(auth.getUserId(), user.id!!, edittextInputMessage.text.toString())
        val content = edittextInputMessage.text.toString().trim()
        Log.d("ChatActivity", "sendMessage() called with: $content")
        firebaseChatRepository.writeNewMessage(message) { success ->
            if (success) {
                edittextInputMessage.text.clear()
                Toast.makeText(this, "Gửi tin nhắn thành công", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Gửi tin nhắn thất bại", Toast.LENGTH_SHORT).show()
            }
        }
    }


    fun listenMessage() {
        val currentUserId = auth.getUserId()
        val chatId = if (currentUserId < user.id!!) {
            "${currentUserId}_${user.id}"
        } else {
            "${user.id}_${currentUserId}"
        }

        firebaseChatRepository.listenMessages(chatId) { message ->
            runOnUiThread {
                messageAdapter.addMessage(message)
                recyclerView.scrollToPosition(messageAdapter.itemCount - 1)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chat)
        init()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}