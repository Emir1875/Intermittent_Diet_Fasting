package com.example.idf

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.idf.databinding.FragmentMessageBinding

class MessageFragment : Fragment() {
    private var _binding: FragmentMessageBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMessageBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val historyList = listOf(
            MessageModel("16 Jam Puasa", "Berhasil diselesaikan • Kemarin", "16:00 Target"),
            MessageModel("14 Jam Puasa", "Berhasil diselesaikan • 2 hari lepas", "14:00 Target"),
            MessageModel("16 Jam Puasa", "Dibatalkan • 3 hari lepas", "08:30 Terhenti")
        )

        binding.rvMessages.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMessages.adapter = MessageAdapter(historyList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}