package com.example.pujaerista_3tib.Explore
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.pujaerista_3tib.databinding.FragmentExploreBinding

class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    private val dataList = listOf(
        mapOf("title" to "Estetik Kamar Tidur", "desc" to "Ide dekorasi minimalis & pencahayaan warm light"),
        mapOf("title" to "OOTD Kasual Hijab", "desc" to "Inspirasi padu padan warna earth tone harian"),
        mapOf("title" to "Resep Pastry & Bakery", "desc" to "Panduan membuat croissant dan soft cookies di rumah"),
        mapOf("title" to "Desain Rumah Japandi", "desc" to "Perpaduan konsep Japanese dan Scandinavian yang melegakan"),
        mapOf("title" to "Ilustrasi Digital Vector", "desc" to "Referensi warna, karakter, dan teknik shading art"),
        mapOf("title" to "Fotografi Mode Potret", "desc" to "Teknik pencahayaan alami & pose candid estetik"),
        mapOf("title" to "Proyek Kerajinan Tangan DIY", "desc" to "Kreasi makrame, clay, dan daur ulang bahan bekas"),
        mapOf("title" to "Inspirasi Nail Art", "desc" to "Tren desain kuku simpel, aura, dan cat eye terbaru"),
        mapOf("title" to "Kutipan Motivasi & Afirmasi", "desc" to "Kata-kata penguat diri dan wallpaper estetik"),
        mapOf("title" to "Rencana Jurnal & Planner", "desc" to "Layout bullet journal bulanan dan pelacak kebiasaan")
    )

    private var currentList = dataList

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showList(dataList)

        binding.listViewItems.setOnItemClickListener { _, _, position, _ ->
            val item = currentList[position]
            Toast.makeText(
                requireContext(),
                "Kamu memilih: ${item["title"]} (${item["desc"]})",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
            override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val keyword = s.toString().trim()
                showList(dataList.filter {
                    it["title"]!!.contains(keyword, ignoreCase = true)
                })
            }
        })
    }

    private fun showList(list: List<Map<String, String>>) {
        currentList = list
        binding.listViewItems.adapter = SimpleAdapter(
            requireContext(),
            list,
            android.R.layout.simple_list_item_2,
            arrayOf("title", "desc"),
            intArrayOf(android.R.id.text1, android.R.id.text2)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}