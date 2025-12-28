package com.facebook_mobile.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook_mobile.R
import com.facebook_mobile.adapter.SuggestedFriendAdapter
import com.facebook_mobile.data.service.RetrofitInstance
import com.facebook_mobile.data.repository.FriendRepository
import com.facebook_mobile.data.repository.UserRepository
import kotlinx.coroutines.launch

class SuggestedFriendsFragment : Fragment() {

    lateinit var listSuggestedFriendsView: RecyclerView
    lateinit var suggestedFriendsAdapter: SuggestedFriendAdapter
    lateinit var editTextSearch: EditText
    lateinit var userRepository: UserRepository
    lateinit var friendRepository: FriendRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view: View = inflater.inflate(R.layout.fragment_suggested_friends, container, false)
        init(view)
        return view
    }

    fun init(view: View) {
        listSuggestedFriendsView = view.findViewById<RecyclerView>(R.id.list_suggested_friends)
        editTextSearch = view.findViewById<EditText>(R.id.edittext_search)
        userRepository = UserRepository(RetrofitInstance.userService)
        friendRepository = FriendRepository(RetrofitInstance.friendService)
        fetchSuggestedFriends()
        findUserByName()
    }

    fun fetchSuggestedFriends() {
        listSuggestedFriendsView.layoutManager = LinearLayoutManager(requireContext())
        suggestedFriendsAdapter = SuggestedFriendAdapter() { friend ->
            lifecycleScope.launch {
                val response = friendRepository.addFriend(friend)
                if (response.isSuccessful) {
                    Toast.makeText(requireContext(), "Thêm bạn bè thành công", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    Toast.makeText(requireContext(), "Thêm bạn bè thất bại", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
        listSuggestedFriendsView.adapter = suggestedFriendsAdapter
        lifecycleScope.launch {
            val users = userRepository.getAllUsers()
            if (!users.isNullOrEmpty()) {
                suggestedFriendsAdapter.submitList(users)
            } else {
                Toast.makeText(requireContext(), "Không người dùng", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }

    fun findUserByName() {
        editTextSearch.setOnEditorActionListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                // Thực hiện tìm kiếm ở đây
                val searchText = editTextSearch.text.toString().trim()
                lifecycleScope.launch {
                    val users = userRepository.findUserByFullName(searchText)
                    if (!users.isNullOrEmpty()) {
                        suggestedFriendsAdapter.submitList(users)
                    }
                }
                true  // đã xử lý action
            } else {
                false  // chưa xử lý
            }

        }

    }
}