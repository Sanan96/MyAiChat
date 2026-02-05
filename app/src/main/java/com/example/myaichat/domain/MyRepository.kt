package com.example.myaichat.domain

interface MyRepository {
    suspend fun invoke(message: Message): String

}