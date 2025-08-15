package com.trungchau.demorecyclerview.screens.basic

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.trungchau.demorecyclerview.databinding.ItemBasicBinding

class BasicAdapter : ListAdapter<String, BasicAdapter.BasicViewHolder>(DiffCallback()) {

    override fun onViewRecycled(holder: BasicViewHolder) {
        Log.d("BasicAdapter", "onViewRecycled")
        super.onViewRecycled(holder)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BasicViewHolder {
        Log.d("BasicAdapter", "onCreateViewHolder")
        val binding = ItemBasicBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BasicViewHolder(binding).apply {
//            setIsRecyclable(false)
        }
    }

    override fun onBindViewHolder(holder: BasicViewHolder, position: Int) {
        Log.d("BasicAdapter", "onBindViewHolder")
        holder.bind(getItem(position))
    }

    class BasicViewHolder(private val binding: ItemBasicBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: String) {
            Log.d("BasicAdapter", "bind")
            binding.itemText.text = item
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<String>() {
        override fun areItemsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
        override fun areContentsTheSame(oldItem: String, newItem: String): Boolean = oldItem == newItem
    }
}