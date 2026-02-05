package com.example.myaichat.adapters

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myaichat.data.RoomMessagesData
import com.example.myaichat.databinding.HistoryItemBinding


class ChatHistoryAdapter(private val removeClick: (Long) -> Unit, private val onOpenChat:(Long) -> Unit) :
    ListAdapter<RoomMessagesData, ChatHistoryAdapter.ViewHolder>(MyDiffutill()) {

    class ViewHolder(val binding: HistoryItemBinding) : RecyclerView.ViewHolder(binding.root) {

    }


    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = HistoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        holder.binding.textView3.text = item.message

        holder.binding.removeBttn.setOnClickListener {
            item.chatId?.let (removeClick)

        }
        val max = 30
        holder.binding.textView3.text =
            if (item.message.length > max) {
                item.message.take(max) + "..."
            } else item.message

        holder.binding.textView3.setOnClickListener {
            item.chatId?.let ( onOpenChat)
        }

    }


    open class MyDiffutill : DiffUtil.ItemCallback<RoomMessagesData>() {
        override fun areItemsTheSame(
            oldItem: RoomMessagesData,
            newItem: RoomMessagesData
        ): Boolean {
            return newItem == oldItem
        }

        override fun areContentsTheSame(
            oldItem: RoomMessagesData,
            newItem: RoomMessagesData
        ): Boolean {
            return newItem == oldItem
        }

    }


}