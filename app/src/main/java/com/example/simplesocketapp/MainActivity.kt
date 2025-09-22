package com.example.simplesocketapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private lateinit var textView: TextView
    private lateinit var editText: EditText
    private lateinit var sendBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textView = findViewById(R.id.textView)
        editText = findViewById(R.id.editText)
        sendBtn = findViewById(R.id.sendBtn)

        SocketManager.connect()

        // Listen for messages
        SocketManager.on("message") { args ->
            runOnUiThread {
                val data = args[0] as JSONObject
                val msg = data.toString()
                Log.d("Socket", "Received: $msg")
                textView.append("\n$msg")
            }
        }

        sendBtn.setOnClickListener {
            val msg = editText.text.toString().trim()
            if (msg.isNotEmpty()) {
                SocketManager.sendMessage(msg)
                editText.setText("")
            }
        }
    }
}