package com.facebook_mobile.data.socket

import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import ua.naiksoftware.stomp.Stomp
import ua.naiksoftware.stomp.StompClient


class WebSocketManager(private val baseUrl: String) {

    private var stompClient: StompClient? = null
    private val disposables = CompositeDisposable()

    fun connect(onMessageReceived: (String) -> Unit) {
        stompClient = Stomp.over(Stomp.ConnectionProvider.OKHTTP, "$baseUrl/ws/websocket")
        stompClient?.connect()

        // Subscribe tin nhắn riêng (dùng queue)
        addDisposable(
            stompClient?.topic("/user/queue/messages")
                ?.subscribe { topicMessage ->
                    onMessageReceived(topicMessage.payload)
                }
        )
    }

    fun sendMessage(destination: String, payload: String) {
        stompClient?.send(destination, payload)?.subscribe()
    }

    private fun addDisposable(disposable: Disposable?) {
        disposable?.let { disposables.add(it) }
    }

    fun disconnect() {
        disposables.clear()
        stompClient?.disconnect()
    }
}