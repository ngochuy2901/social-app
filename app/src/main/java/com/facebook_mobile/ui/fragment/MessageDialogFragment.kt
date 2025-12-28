package com.facebook_mobile.ui.fragment


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.adapter.UserAdapter
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.repository.UserRepository
import kotlinx.coroutines.launch


class MessageDialogFragment : DialogFragment() {

    lateinit var btnCancel: Button
    lateinit var messageView: RecyclerView
    lateinit var userRepository: UserRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun init(view: View) {
        userRepository = UserRepository(RetrofitInstance.userService)
        btnCancel = view.findViewById<Button>(R.id.btn_cancel)
        messageView = view.findViewById<RecyclerView>(R.id.list_message)
        btnCancel.setOnClickListener {
            dismiss()
        }
        fetchMessage()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_message_dialog, container, false)
        init(view)
        return view
    }

    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    }

    fun fetchMessage() {
        messageView.layoutManager = LinearLayoutManager(requireContext())
        val messageAdapter = UserAdapter()
        messageView.adapter = messageAdapter
        lifecycleScope.launch {
            val users = userRepository.getAllUsers()
            if (!users.isNullOrEmpty()) {
                messageAdapter.submitListUser(users)
            } else {
                Toast.makeText(requireContext(), "Không người dùng", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

}