package com.example.idf

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.idf.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "IDF Dashboard"

        // Set sub-tab awal ke Fasting (Progress IF / Start IF)
        if (savedInstanceState == null) {
            replaceSubFragment(FastingFragment())
        }

        binding.btnTabFasting.setOnClickListener { replaceSubFragment(FastingFragment()) }
        binding.btnTabWater.setOnClickListener { replaceSubFragment(WaterFragment()) }
        binding.btnTabProgress.setOnClickListener { replaceSubFragment(ProgressFragment()) }
    }

    private fun replaceSubFragment(fragment: Fragment) {
        childFragmentManager.beginTransaction()
            .replace(binding.fragmentContainer.id, fragment)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}