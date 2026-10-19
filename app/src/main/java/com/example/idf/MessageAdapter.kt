package com.example.idf

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.bumptech.glide.Glide
import com.example.idf.databinding.ItemMessageBinding
import com.google.android.material.snackbar.Snackbar

class MessageAdapter(
    context: Context,
    private val messages: List<MessageModel>
) : ArrayAdapter<MessageModel>(context, 0, messages) { //[cite: 72, 73]

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding = ItemMessageBinding.inflate(LayoutInflater.from(context), parent, false) //[cite: 73]
        val view = binding.root
        val data = messages[position] //[cite: 73]

        // Load Foto dari URL memakai Glide[cite: 70, 73]
        Glide.with(context)
            .load(data.avatarUrl)
            .into(binding.avatarImg) //[cite: 73]

        binding.textSender.text = data.senderName //[cite: 73]
        binding.textMessage.text = data.messageText //[cite: 73]

        // Aksi Klik per baris[cite: 70, 73]
        view.setOnClickListener {
            Snackbar.make(
                parent,
                "Pesan dari ${data.senderName}: ${data.messageText}",
                Snackbar.LENGTH_SHORT
            ).show() //[cite: 73]
        }

        return view //[cite: 73]
    }
}