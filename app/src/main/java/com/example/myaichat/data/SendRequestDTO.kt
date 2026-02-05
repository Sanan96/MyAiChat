package com.example.myaichat.data

data class SendRequestDTO(
    val model: String,
    val messages: List<RoleContentDTO>
)
