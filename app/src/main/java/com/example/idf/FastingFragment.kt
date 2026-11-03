package com.example.idf

import android.os.Bundle
import android.os.CountDownTimer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.idf.databinding.FragmentFastingBinding

class FastingFragment : Fragment() {
    private var _binding: FragmentFastingBinding? = null
    private val binding get() = _binding!!

    private var countDownTimer: CountDownTimer? = null
    private var isFastingRunning = false
    private val fastingTimeInMillis: Long = 16 * 60 * 60 * 1000 // Contoh 16 Jam IF

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFastingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnStartFasting.setOnClickListener {
            if (!isFastingRunning) {
                startFastingTimer(fastingTimeInMillis)
            } else {
                Toast.makeText(requireContext(), "Puasa sedang berjalan!", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnResetFasting.setOnClickListener {
            resetFastingTimer()
        }
    }

    private fun startFastingTimer(duration: Long) {
        countDownTimer = object : CountDownTimer(duration, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val hours = (millisUntilFinished / 1000) / 3600
                val minutes = ((millisUntilFinished / 1000) % 3600) / 60
                val seconds = (millisUntilFinished / 1000) % 60

                binding.tvTimer.text = String.format("%02d:%02d:%02d", hours, minutes, seconds)
            }

            override fun onFinish() {
                binding.tvTimer.text = "00:00:00"
                isFastingRunning = false
                Toast.makeText(requireContext(), "Selamat! Puasa anda selesai.", Toast.LENGTH_LONG).show()
            }
        }.start()

        isFastingRunning = true
        binding.btnStartFasting.isEnabled = false
    }

    private fun resetFastingTimer() {
        countDownTimer?.cancel()
        isFastingRunning = false
        binding.tvTimer.text = "16:00:00"
        binding.btnStartFasting.isEnabled = true
        Toast.makeText(requireContext(), "Progress puasa telah di-reset", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        countDownTimer?.cancel()
        _binding = null
    }
}