package com.example.chatapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.chatapp.data.model.Message
import com.example.chatapp.data.repository.ChatRepository

class ChatViewModel: ViewModel() {
    private val repository = ChatRepository()

    private  val  _message = MutableLiveData<Message>()
    val message : LiveData<Message> = _message

    fun sendMessage(senderId: String,messageText: String)
    {
        val message = Message(senderId, messageText)
        repository.sendMessage(message)



    }


    fun observeMessage(){
        repository.sendMessage{
            list->_message.value= list
        }
    }
}