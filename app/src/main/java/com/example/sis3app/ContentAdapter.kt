package com.example.sis3app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.sis3app.databinding.ItemContentBinding

class ContentAdapter(
    private val imageUrl: String,
    private val contentText: String
) : RecyclerView.Adapter<ContentAdapter.ContentViewHolder>() {

    class ContentViewHolder(val binding: ItemContentBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContentViewHolder {
        val binding = ItemContentBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ContentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContentViewHolder, position: Int) {
        Glide.with(holder.binding.imageViewItem.context)
            .load(imageUrl)
            .into(holder.binding.imageViewItem)

        holder.binding.textViewItem.text = contentText
    }

    override fun getItemCount(): Int = 1
}
