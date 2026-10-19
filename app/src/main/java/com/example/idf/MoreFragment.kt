package com.example.idf

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.idf.databinding.FragmentMoreBinding

class MoreFragment : Fragment() {
    private var _binding: FragmentMoreBinding? = null
    private val binding get() = _binding!!

    // Data edukasi & artikel IDF (Latihan 5.2)[cite: 68, 74]
    private val dataListWithDesc = listOf(
        mapOf("title" to "Metode 16:8", "desc" to "Puasa 16 jam dan jendela makan 8 jam."),
        mapOf("title" to "Metode 5:2", "desc" to "Makan normal 5 hari, kurangi kalori 2 hari."),
        mapOf("title" to "Manfaat Autophagy", "desc" to "Proses pembersihan sel rusak saat puasa."),
        mapOf("title" to "Pentingnya Hidrasi", "desc" to "Minum air putih membantu proses pembuangan racun."),
        mapOf("title" to "Tips Berbuka", "desc" to "Awali dengan makanan ringan & rendah gula."),
        mapOf("title" to "Olahraga saat Puasa", "desc" to "Lakukan kardio ringan mendekati jam berbuka."),
        mapOf("title" to "Pengaturan Pengingat", "desc" to "Atur alarm puasa dan jadwal minum air."),
        mapOf("title" to "Tentang Aplikasi IDF", "desc" to "Versi 1.0.0 - Pemrograman Mobile.")
    ) //[cite: 68, 74]

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar) //[cite: 65]
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "More & Education"

        // Menggunakan SimpleAdapter dengan simple_list_item_2[cite: 68, 69]
        val adapter = SimpleAdapter(
            requireContext(),
            dataListWithDesc,
            android.R.layout.simple_list_item_2, //[cite: 69]
            arrayOf("title", "desc"), //[cite: 69]
            intArrayOf(android.R.id.text1, android.R.id.text2) //[cite: 69]
        )

        binding.listViewItems.adapter = adapter //[cite: 69]

        binding.listViewItems.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = dataListWithDesc[position]
            val title = selectedItem["title"]
            Toast.makeText(requireContext(), "Membuka: $title", Toast.LENGTH_SHORT).show() //[cite: 69]
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}