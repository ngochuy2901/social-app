package com.facebook_mobile.data.repository

import android.util.Log
import android.widget.Toast
import com.facebook_mobile.data.model.Message
import com.google.firebase.database.ChildEventListener
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase

class FirebaseChatRepository {
    private val firebaseDatabase = FirebaseDatabase.getInstance()
    private val chatsRef = firebaseDatabase.getReference("chats")
    fun writeNewMessage(message: Message, onResult: (Boolean) -> Unit) {
        // Tạo chatId duy nhất cho cặp sender - receiver
        val chatId = if (message.senderId < message.receiverId) {
            "${message.senderId}_${message.receiverId}"
        } else {
            "${message.receiverId}_${message.senderId}"
        }
        Log.d("FirebaseChatRepository", "Sending to chatId=$chatId")
        // Push tin nhắn vào node messages của chatId
        chatsRef.child(chatId).child("messages").push().setValue(message)
            .addOnSuccessListener {
                // Thành công
                onResult(true)
            }
            .addOnFailureListener {
                Log.e("FirebaseChatRepository", "Failed to send message", it)
                // Thất bại
                onResult(false)
            }
    }

    // Nhận tin nhắn realtime
    fun listenMessages(
        chatId: String,
        onMessageReceived: (Message) -> Unit
    ) {
        Log.d("FirebaseChatRepository", "Listening to chatId=$chatId")
        chatsRef.child(chatId).child("messages")
            .addChildEventListener(object : ChildEventListener {
                override fun onChildAdded(snapshot: DataSnapshot, prevKey: String?) {
                    val message = snapshot.getValue(Message::class.java)
                    if (message != null) {
                        onMessageReceived(message)
                    }
                }

                override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onChildRemoved(snapshot: DataSnapshot) {}
                override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
                override fun onCancelled(error: DatabaseError) {}
            })
    }
}