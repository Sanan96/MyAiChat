package com.example.myaichat.domain

import android.util.Log
import javax.inject.Inject

class SendRequestUseCase @Inject constructor (private val repository: MyRepository) {
    suspend fun invoke(message: Message): String{
        return repository.invoke(message)
    }
}