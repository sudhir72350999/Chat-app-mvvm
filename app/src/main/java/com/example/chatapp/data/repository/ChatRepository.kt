package com.example.chatapp.data.repository

import com.example.chatapp.data.model.Message

class ChatRepository {
    private val database: FirebaseDatabase.getInstance.getReference("message")

    fun sendMessage(message: Message){
        val  key = database.push().key
        key?.let{
            database.child(it).setValue(message)
        }

    }


    private getMessage(listener: List<Message>->Unit){

        database.addValueEventListener(object : ValueEventListener){
            override fun onDataChange(snapshot:DataSnapshot) {
                val message = mutableListOf<Message>()
                snapshot.children.forEach {
                    val message = it.getValue(Message::class.java)
                    message?.let { m ->
                        message.add(m)
                    }
                    listener(message)
                }

            })
            override fun onCancelled(error: DatabaseError){

            }

            }
        }
    }

}