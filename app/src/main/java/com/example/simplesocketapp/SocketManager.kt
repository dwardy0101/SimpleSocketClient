package com.example.simplesocketapp


import android.util.Log
import io.socket.client.IO
import io.socket.client.Socket
import org.json.JSONObject

object SocketManager {
    private var socket: Socket? = null
    private const val SERVER_URL = "https://simplesocket-production.up.railway.app"
    // Emulator -> 10.0.2.2, Real device -> your PC IP (192.168.x.x:3000)

    private fun getSocket(): Socket {
        if (socket == null) {
            try {
                socket = IO.socket(SERVER_URL)
                Log.d("Socket", "Created socket with URL: $SERVER_URL")
            } catch (e: Exception) {
                Log.e("Socket", "Error creating socket", e)
            }
        }
        return socket!!
    }

    fun connect() {
        getSocket().connect()
    }

    fun disconnect() {
        socket?.disconnect()
    }

    fun on(event: String, listener: (args: Array<Any>) -> Unit) {
        getSocket().on(event) { args -> listener(args) }
    }

    fun off(event: String) {
        getSocket().off(event)
    }

    fun sendMessage(message: String) {
        val obj = JSONObject().apply {
            put("text", message)
        }
        getSocket().emit("message", obj)
    }
}