package com.example.chatapp.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.chatapp.R
import com.example.chatapp.data.model.Message

class MessageAdapter(private val message: List<Message>,private val currrentUserId:String)

    : RecyclerView.Adapter<RecyclerView.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        val layout  = if(viewType==VIEW_TYPE_SENT) R.layout.item_message_sent
        else R.layout.item_message_receive
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item,parent,false)
        return if(viewType==VIEW_TYPE_SENT) SentViewHolder(view)
        else RecieveViewHolder(view)
    }

    companion object{
        const val VIEW_TYPE_SENT = 1
        const val VIEW_TYPE_RECIEVED =2
    }

    inner class  SentViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val messageText: TextView = itemView.findViewById(R.id.messagetext)
    }

    inner class RecieveViewHolder(itemView:View): RecyclerView.ViewHolder(itemView){
        val messageText :TextView = itemView.findViewById(R.id.messagetext)

    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {

        val message = message[position]
        if(holder is  SentViewHolder){
            holder.messageText.text = message.message

        }else if(holder is RecieveViewHolder){
            holder.messageText.text = message.message
        }

    }

    override fun getItemCount(): Int {
    return message.size
    }









}