package com.example.idf

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.idf.databinding.FragmentMessageBinding

class MessageFragment : Fragment() {
    private var _binding: FragmentMessageBinding? = null
    private val binding get() = _binding!!

    private val messageList = listOf(
        MessageModel("Dr. Alya", "Jangan lupa minum air 2L hari ini!", "https://avatar.iran.liara.run/public/1"),
        MessageModel("Coach Budi", "Sisa waktu fasting kamu 2 jam lagi, semangat!", "https://avatar.iran.liara.run/public/2"),
        MessageModel("IDF System", "Jadwal berbuka puasa dimulai pukul 18:00.", "https://avatar.iran.liara.run/public/3"),
        MessageModel("Citra", "Artikel tentang Autophagy sudah tersedia di tab More.", "https://avatar.iran.liara.run/public/4"),
        MessageModel("Dika", "Selamat! Kamu telah menyelesaikan puasa 16 jam.", "https://avatar.iran.liara.run/public/5")
    ) //[cite: 72]

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMessageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar) //[cite: 65]
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Messages" //[cite: 65]

        val adapter = MessageAdapter(requireContext(), messageList) //[cite: 73]
        binding.listMessageItems.adapter = adapter //[cite: 73]
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}