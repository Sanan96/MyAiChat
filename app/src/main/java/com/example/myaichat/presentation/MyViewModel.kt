package com.example.myaichat.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.example.myaichat.data.AppDatabase
import com.example.myaichat.data.RoomMessagesData
import com.example.myaichat.domain.Message
import com.example.myaichat.domain.SendRequestUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyViewModel @Inject constructor(
    private val useCase: SendRequestUseCase,
    private val database: AppDatabase
) : ViewModel() {
    private val _model = MutableLiveData<List<Message>>()
    val model: LiveData<List<Message>> = _model

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    val allUsers: LiveData<List<RoomMessagesData>> = database.userDao().getAllMessages()

    var currentChatId: Long? = null

    fun startNewChat() {
        currentChatId = System.currentTimeMillis()
    }

    val firstMessage: LiveData<List<RoomMessagesData>> =
            allUsers.map { list ->
                list.groupBy { it.chatId }
                    .map { it.value.first() }
            }


    fun insert(user: RoomMessagesData) = viewModelScope.launch {
        database.userDao().insert(user)
    }

    fun delete(chatId: Long) = viewModelScope.launch {
        database.userDao().delete(chatId)
    }

    fun getAllMessagesByChat(chatId: Long) : LiveData<List<RoomMessagesData>>{
       return database.userDao().getAllMessagesInChat(chatId)
    }

    fun sendRequest(message: Message) {
        val current = _model.value ?: emptyList()
        _model.value = current + message

        if (message.message.isBlank()) {
            _error.value = "Пустое сообщение"
        }


        val chatId = currentChatId!!

        viewModelScope.launch {
            try {

                val response = useCase.invoke(message)

                val botMessage = Message(response, false)
                val botMess = RoomMessagesData(message = response, isUser = false, chatId = chatId)
                insert(botMess)
                _model.postValue((_model.value ?: emptyList()) + botMessage)
            } catch (
                e: Exception
            ) {
                _error.postValue(e.message ?: "Ошибка запроса")
            }
        }
    }
}