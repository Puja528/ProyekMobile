package com.example.pujaerista_3tib.Home.saved

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.pujaerista_3tib.Home.detail.DetailActivity
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.data.AppDatabase
import com.example.pujaerista_3tib.data.dao.KoleksiDao
import com.example.pujaerista_3tib.data.entity.KaryaEntity
import com.example.pujaerista_3tib.databinding.FragmentSavedListBinding
import com.google.android.material.imageview.ShapeableImageView
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SavedListFragment : Fragment() {

    private var _binding: FragmentSavedListBinding? = null
    private val binding get() = _binding!!

    private lateinit var koleksiDao: KoleksiDao
    private var userId: Int = 1
    private var filterType: String = FILTER_SEMUA

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            userId = it.getInt(ARG_USER_ID, 1)
            filterType = it.getString(ARG_FILTER_TYPE, FILTER_SEMUA)
        }
        koleksiDao = AppDatabase.getInstance(requireContext()).koleksiDao()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSavedListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                koleksiDao.getKaryaTersimpan(userId).collectLatest { listKarya ->
                    val filtered = when (filterType) {
                        FILTER_KARYA -> listKarya
                        FILTER_SENIMAN -> emptyList()
                        else -> listKarya
                    }
                    renderStaggeredGrid(filtered)
                }
            }
        }
    }

    private fun renderStaggeredGrid(items: List<KaryaEntity>) {
        val currentBinding = _binding ?: return
        currentBinding.colSavedLeft.removeAllViews()
        currentBinding.colSavedRight.removeAllViews()

        val inflater = LayoutInflater.from(requireContext())
        val density = resources.displayMetrics.density

        items.forEachIndexed { index, karya ->
            val card = inflater.inflate(R.layout.item_saved_card, null, false) as FrameLayout

            val heightDp = if (index % 4 == 0 || index % 4 == 3) 196 else 148
            card.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                (heightDp * density).toInt()
            ).apply {
                bottomMargin = (14 * density).toInt()
            }

            val imgArt = card.findViewById<ShapeableImageView>(R.id.imgSavedArt)
            val btnFav = card.findViewById<ImageView>(R.id.btnToggleFav)

            loadKaryaImage(imgArt, karya.gambarUri)

            card.setOnClickListener {
                val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                    putExtra("user_id", userId)
                    putExtra("karya_id", karya.id)
                    putExtra("art_title", karya.judul)
                    putExtra("art_artist", karya.deskripsi)
                    putExtra("art_category", karya.kategori)
                }
                startActivity(intent)
            }

            btnFav.setOnClickListener {
                viewLifecycleOwner.lifecycleScope.launch {
                    koleksiDao.deleteByKarya(userId = userId, karyaId = karya.id)
                }
            }

            if (index % 2 == 0) {
                currentBinding.colSavedLeft.addView(card)
            } else {
                currentBinding.colSavedRight.addView(card)
            }
        }
    }

    private fun loadKaryaImage(imageView: ShapeableImageView, gambarUri: String) {
        if (gambarUri.isBlank()) return

        val resId = resources.getIdentifier(gambarUri, "drawable", requireContext().packageName)
        if (resId != 0) {
            imageView.setImageResource(resId)
            return
        }

        runCatching {
            imageView.setImageURI(Uri.parse(gambarUri))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val FILTER_SEMUA = "SEMUA"
        const val FILTER_KARYA = "KARYA"
        const val FILTER_SENIMAN = "SENIMAN"

        private const val ARG_USER_ID = "arg_user_id"
        private const val ARG_FILTER_TYPE = "arg_filter_type"

        fun newInstance(userId: Int, filterType: String): SavedListFragment {
            return SavedListFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_USER_ID, userId)
                    putString(ARG_FILTER_TYPE, filterType)
                }
            }
        }
    }
}