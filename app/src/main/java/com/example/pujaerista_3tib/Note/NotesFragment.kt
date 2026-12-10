package com.example.pujaerista_3tib.Note

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pujaerista_3tib.R
import com.example.pujaerista_3tib.data.AppDatabase
import com.example.pujaerista_3tib.data.entity.NoteEntity
import com.example.pujaerista_3tib.data.remote.SupabaseClient
import com.example.pujaerista_3tib.databinding.FragmentHomeBinding
import com.example.pujaerista_3tib.databinding.FragmentNotesBinding
import kotlinx.coroutines.launch

class NotesFragment : Fragment() {

    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!
    private lateinit var db: AppDatabase
    private lateinit var adapter: NoteAdapter
    private val notes = mutableListOf<NoteEntity>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Note"

        binding.fabAddNote.setOnClickListener {
            startActivity(Intent(requireContext(), NoteFormActivity::class.java))
        }

        binding.rvNotes.addItemDecoration(
            DividerItemDecoration(
                requireContext(), DividerItemDecoration.VERTICAL
            )
        )

        db = AppDatabase.getInstance(requireContext())
        adapter = NoteAdapter(notes) { note -> deleteNote(note) }
        binding.rvNotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvNotes.adapter = adapter

        fetchNotes()
    }

    override fun onResume() {
        super.onResume()
        if (_binding != null) fetchNotes()
    }

    // Di dalam NotesFragment.kt
    private fun fetchNotes() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = SupabaseClient.api.getAllNotes()
                if (response.isSuccessful && response.body() != null) {
                    val remoteNotes = response.body()!!.map { dto ->
                        NoteEntity(
                            id = dto.id ?: 0,
                            title = dto.title,
                            content = dto.content,
                            imagePath = dto.imageUrl
                        )
                    }
                    notes.clear()
                    notes.addAll(remoteNotes)
                    adapter.notifyDataSetChanged()
                    return@launch
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

            // Fallback ke database Room lokal jika offline
            val localResult = db.noteDao().getAll()
            notes.clear()
            notes.addAll(localResult)
            adapter.notifyDataSetChanged()
        }
    }

    private fun deleteNote(note: NoteEntity) {
        viewLifecycleOwner.lifecycleScope.launch {
            db.noteDao().delete(note)
            fetchNotes()
        }
    }
}