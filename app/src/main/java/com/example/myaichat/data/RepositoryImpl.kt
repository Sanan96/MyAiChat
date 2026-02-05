package com.example.myaichat.data

import android.util.Log
import com.example.myaichat.domain.Message
import com.example.myaichat.domain.MyRepository
import javax.inject.Inject

class RepositoryImpl @Inject constructor(private val apiService: ApiService) : MyRepository {
    override suspend fun invoke(message: Message): String {



        val request = SendRequestDTO(
            "gpt-4o-mini", listOf(
                RoleContentDTO(
                    "user", message.message
                )
            )
        )
        
        val response = apiService.sendRequest(request)

        return response.choices.first().message.content

    }


}