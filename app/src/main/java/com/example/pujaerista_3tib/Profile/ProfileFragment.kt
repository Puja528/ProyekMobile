package com.example.pujaerista_3tib.Profile

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pujaerista_3tib.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    private val dataList = listOf(
        "Account", "Chat Settings", "Privacy & Security", "Data and Storage",
        "Chat Folders", "Devices", "Power Saving", "Language", "Aeris Premium",
        "Aeris Stars", "Aeris Business", "Send a Gift", "Ask a Question", "Aeris FAQ",
        "Aeris Features", "Privacy Policy"
    )
//    private val dataListWithDesc = listOf(
//        mapOf("title" to "Account", "desc" to "Number, Username, Bio"),
//        mapOf("title" to "Chat Settings", "desc" to "Wallpaper, Night Mode, Animations"),
//        mapOf("title" to "Privacy & Security", "desc" to "Last Seen, Devices, Passkeys"),
//        mapOf("title" to "Notifications", "desc" to "Sounds, Calls, Badges"),
//        mapOf("title" to "Data and Storage", "desc" to "Media download settings"),
//        mapOf("title" to "Chat Folders", "desc" to "Short chat into folders"),
//        mapOf("title" to "Devices", "desc" to "Manage connected devices"),
//        mapOf("title" to "Power Saving", "desc" to "Reduce power usage on low charge"),
//        mapOf("title" to "Language", "desc" to "English")
//    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Profile"

        // Adapter: penghubung dataList dengan layout simple_list_item_1
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_list_item_1,
            dataList
        )
        // Hubungkan listViewItems dengan adapter
        binding.listViewItems.adapter = adapter
        // Aksi saat item diklik
        binding.listViewItems.setOnItemClickListener { _, _, position, _ ->
            val selectedItem = dataList[position]
            Toast.makeText(
                requireContext(), "Kamu memilih: $selectedItem",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}