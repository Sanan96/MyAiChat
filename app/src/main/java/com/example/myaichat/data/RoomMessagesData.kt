package com.example.myaichat.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class RoomMessagesData(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "message")
    val message: String,
    @ColumnInfo(name = "is_User")
    val isUser: Boolean,
    @ColumnInfo(name = "chat_Id")
    var chatId: Long?

    )

