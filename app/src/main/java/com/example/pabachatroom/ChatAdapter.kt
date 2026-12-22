package com.example.pabachatroom

import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(
    private var messages: List<ChatMessage>,
    private val myUsername: String
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_RIGHT = 1
        const val TYPE_LEFT = 2
    }
}