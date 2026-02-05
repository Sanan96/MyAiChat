package com.example.myaichat

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myaichat.adapters.MessagesAdapter
import com.example.myaichat.data.RoomMessagesData
import com.example.myaichat.databinding.ActivityMainBinding
import com.example.myaichat.domain.Message
import com.example.myaichat.presentation.MyViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: MessagesAdapter
    val viewModel: MyViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = MessagesAdapter()
        binding.rv.layoutManager = LinearLayoutManager(this)
        binding.rv.adapter = adapter


        viewModel.error.observe(this) {
            Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
        }

        binding.backBtn.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }

        val chatIdFromIntent = intent.getLongExtra("chat_screen", -1)

        if (chatIdFromIntent != -1L) {

            viewModel.currentChatId = chatIdFromIntent

            viewModel.getAllMessagesByChat(chatIdFromIntent).observe(this) { tt ->
                adapter.submitList(
                    tt.map { Message(it.message, it.isUser) }

                )
                binding.rv.scrollToPosition(tt.size - 1)

            }

        } else {
            viewModel.model.observe(this) { messages ->
                adapter.submitList(messages) {
                    binding.rv.scrollToPosition(messages.size - 1)
                }
            }
        }



        binding.sendBttn.setOnClickListener {

            if (viewModel.currentChatId == null) {
                viewModel.startNewChat()
            }

            val text = binding.editText.text.toString()
            if (text.isBlank()) return@setOnClickListener

            lifecycleScope.launch {
                val chatId = viewModel.currentChatId!!
                viewModel.sendRequest(Message(text, true))
                val user = RoomMessagesData(message = text, isUser = true, chatId = chatId)
                viewModel.insert(user)
                binding.editText.text.clear()

            }

        }


    }
}