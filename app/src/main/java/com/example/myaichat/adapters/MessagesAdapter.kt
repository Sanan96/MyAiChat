package com.example.myaichat.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.myaichat.databinding.ItemLayoutBinding
import com.example.myaichat.databinding.ItemLayoutBotBinding
import com.example.myaichat.domain.Message

class MessagesAdapter : ListAdapter<Message, RecyclerView.ViewHolder>(MyDiffutill()) {


    class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
    }

    class ViewHolderBot(val binding: ItemLayoutBotBinding) : RecyclerView.ViewHolder(binding.root) {

    }


    companion object {
        private const val TYPE_TEXT_USER = 0
        private const val TYPE_TEXT_BOT = 1
    }


    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).isUser)
            TYPE_TEXT_USER else  TYPE_TEXT_BOT

    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_TEXT_USER -> {
                val binding =
                    ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return ViewHolder(binding)
            }

            TYPE_TEXT_BOT -> {
                val binding =
                    ItemLayoutBotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                return ViewHolderBot(binding)
            }

            else ->
                throw IllegalArgumentException("error")

        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        val item = getItem(position)
        when(holder){
            is ViewHolder -> {
                holder.binding.textView2.text = item.message
            }
            is ViewHolderBot -> {
                holder.binding.textView.text = item.message

            }
        }

    }

    open class MyDiffutill : DiffUtil.ItemCallback<Message>() {
        override fun areItemsTheSame(
            oldItem: Message,
            newItem: Message
        ): Boolean {
            return oldItem.message == newItem.message && oldItem.isUser == newItem.isUser
        }

        override fun areContentsTheSame(
            oldItem: Message,
            newItem: Message
        ): Boolean {
            return oldItem == newItem
        }

    }

}