package com.example.myaichat

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myaichat.adapters.ChatHistoryAdapter
import com.example.myaichat.data.RoomMessagesData
import com.example.myaichat.databinding.ActivityHistoryBinding
import com.example.myaichat.presentation.MyViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class HistoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryBinding
    private lateinit var adapter: ChatHistoryAdapter
    val viewModel: MyViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        fun openChatScreen(chatId:Long){
            val intent = Intent (this, MainActivity::class.java)
            intent.putExtra("chat_screen", chatId)
            startActivity(intent)
        }

        adapter = ChatHistoryAdapter(
            onOpenChat =
                { chatId ->
                    openChatScreen(chatId)
                },
            removeClick = {chatId ->
                viewModel.delete(chatId)
            },
        )

        binding.rv.layoutManager = LinearLayoutManager(this)
        binding.rv.adapter = adapter


        viewModel.firstMessage.observe(this){list ->
        adapter.submitList(list)
        }


        binding.newChatBttn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

        }



    }
}