package com.example.idf

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.idf.databinding.FragmentMoreBinding

class MoreFragment : Fragment() {
    private var _binding: FragmentMoreBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.tvInfoTitle.text = "Panduan & Informasi IF"
        binding.tvInfoDescription.text = """
            Intermittent Fasting (IF) adalah corak pemakanan yang berselang-selik antara tempoh berpuasa dan makan.
            
            Kaedah Popular:
            • 16/8: 16 jam berpuasa, 8 jam tempoh makan.
            • 18/6: 18 jam berpuasa, 6 jam tempoh makan.
            
            Manfaat:
            1. Membantu penurunan berat badan.
            2. Meningkatkan sensitiviti insulin.
            3. Membantu proses pembaikan sel (Autophagy).
        """.trimIndent()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}