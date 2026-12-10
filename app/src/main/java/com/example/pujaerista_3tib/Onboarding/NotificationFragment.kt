package com.example.pujaerista_3tib.Onboarding

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.databinding.FragmentNotificationBinding

class NotificationFragment : Fragment() {
    private var _binding: FragmentNotificationBinding? = null
    private val binding get() = _binding!!
    private val messageList = listOf(
        NotificationModel("Pinterest", "Pin Anda mendapatkan 500+ simpanan minggu ini!", "https://i.pravatar.cc/150?img=1"),
        NotificationModel("Dina Architecture", "mulai mengikuti papan 'Desain Rumah Minimalis' Anda.", "https://i.pravatar.cc/150?img=2"),
        NotificationModel("Trending Now", "10 Ide Resep Makan Malam Praktis yang Wajib Dicoba.", "https://i.pravatar.cc/150?img=3"),
        NotificationModel("Style Inspiration", "Inspirasi OOTD Kasual Musim Kebugaran untuk Anda.", "https://i.pravatar.cc/150?img=4"),
        NotificationModel("Rian Wijaya", "menyimpan Pin Anda ke papan 'Fotografi Lanskap'.", "https://i.pravatar.cc/150?img=5"),
        NotificationModel("Home Decor Daily", "Ide dekorasi kamar tidur estetik terbaru berdasarkan pencarian Anda.", "https://i.pravatar.cc/150?img=6"),
        NotificationModel("Maya Art", "mulai mengikuti Anda.", "https://i.pravatar.cc/150?img=7"),
        NotificationModel("Pinterest", "Seseorang mencoba masuk ke akun Anda. Periksa keamanan sekarang.", "https://i.pravatar.cc/150?img=8"),
        NotificationModel("Craft & DIY", "20 Proyek Kerajinan Tangan Mudah untuk Akhir Pekan.", "https://i.pravatar.cc/150?img=9"),
        NotificationModel("Siti Rahma", "mengomentari Pin Anda: 'Bagus banget inspirasinya!'", "https://i.pravatar.cc/150?img=10")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentNotificationBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Notification"

        val adapter = NotificationAdapter(requireContext(), messageList)
        binding.listMessageItems.adapter = adapter

        setHasOptionsMenu(true)
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.message_toolbar_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_tutorial -> {
                val intent = Intent(requireContext(), OnboardingActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}