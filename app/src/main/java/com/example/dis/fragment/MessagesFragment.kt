package com.example.dis.fragment
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.dis.R
import com.example.dis.adapter.MessageAdapter
import com.example.dis.adapter.ChatMessage


class MessagesFragment : Fragment(R.layout.fragment_messages) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val recyclerView = view.findViewById<RecyclerView>(R.id.messages_recycler)
        recyclerView.layoutManager = LinearLayoutManager(context)
        val sampleMessages = listOf(
            ChatMessage("Nm", "12:24pm", false),
            ChatMessage("Just lounging on your laptop", "12:25pm", false),
            ChatMessage("Hey, what are you up to?", "12:19pm", true),
            ChatMessage("Warming it up", "12:28pm", false),
            ChatMessage("I don’t think laptops need to be warmed up", "12:30pm", true),
            ChatMessage("You never know, it might get cold and catch a virus", "12:31pm", false),
            ChatMessage("That’s not how viruses work", "12:35pm", true),
            ChatMessage("Well I’m no computer expert, I’m just a cat", "12:37pm", false),
            ChatMessage("But I do know a thing about being cozy", "12:37pm", false)
        )
        recyclerView.adapter = MessageAdapter(sampleMessages)
    }
}
