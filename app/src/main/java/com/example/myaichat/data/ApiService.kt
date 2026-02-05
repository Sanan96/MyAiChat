package com.example.myaichat.data

import com.example.myaichat.domain.Message
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("chat/completions")
   suspend fun sendRequest (@Body sendRequestDTO: SendRequestDTO): ResponseDTO

}

