package com.example.myaichat.data


import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: RoomMessagesData)

    @Query("SELECT * FROM users")
    fun getAllMessages(): LiveData<List<RoomMessagesData>>

    @Query("SELECT * FROM users WHERE chat_Id = :chatId")
    fun getAllMessagesInChat(chatId: Long): LiveData<List<RoomMessagesData>>

    @Query ("DELETE FROM users WHERE chat_Id = :chatId ")
    suspend fun delete(chatId: Long)
}