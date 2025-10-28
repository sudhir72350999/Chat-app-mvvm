package com.example.chatapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.chatapp.ui.MessageAdapter
import com.example.chatapp.viewmodel.ChatViewModel
import java.security.MessageDigest

class MainActivity : AppCompatActivity() {
    private  lateinit var  recyclerView: RecyclerView
    private lateinit var messagedttext = EditText
    private lateinit var  sendBtn : Button
    private lateinit var viewModel: ChatViewModel
    private val currentUserId = "user123"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerViewChat)
        recyclerView.layoutManager = LinearLayoutManager(this
        )

        messagedttext = findViewById(R.id.messageEdt)
        sendBtn = findViewById(R.id.sendBtn
        )

        viewModel = ViewModelProvider(this).get(ChatViewModel::class.java)

        viewModel.observeMessage()


        viewModel.message.observe(this){
            message -> recyclerView.adapter = MessageAdapter(message,currentUserId)
            recyclerView.scrollToPosition(message.size-1)

        }


        sendBtn.setOnClickListener {
            val messatext = messagedttext.text.toString()
            if(messatext.isNotEmpty()){
                viewModel.sendMessage(currentUserId,messatext)
                messagedttext.text.clear()
            }
        }
    }
}