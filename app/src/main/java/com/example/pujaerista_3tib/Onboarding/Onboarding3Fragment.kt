package com.example.pujaerista_3tib.Onboarding

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.LoginActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.FragmentOnboarding3Binding

class Onboarding3Fragment : Fragment(R.layout.fragment_onboarding3) {

    private var _binding: FragmentOnboarding3Binding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentOnboarding3Binding.bind(view)

        binding.btnGetStarted.setOnClickListener {
            // Pindah ke LoginActivity (atau MainActivity)
            val intent = Intent(requireActivity(), LoginActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}