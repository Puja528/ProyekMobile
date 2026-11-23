package com.example.pujaerista_3tib.Note

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pujaerista_3tib.data.entity.NoteEntity
import com.example.pujaerista_3tib.databinding.ItemNoteBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import java.io.File

class NoteAdapter( //mengambil daftar data notes dari NoteEntity
    private val notes: List<NoteEntity>,
    private val onDelete: (NoteEntity) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(val binding: ItemNoteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        val binding = ItemNoteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        val note = notes[position]
        holder.binding.tvTitle.text = note.title //menampilkan judul
        holder.binding.tvContent.text = note.content //menampilkan konten

        val imagePath = note.imagePath //menampilkan gambar
        if (!imagePath.isNullOrBlank()) { //cek apakah gambar ada di lokasi
            val file = File(imagePath)
            if (file.exists()) {
                holder.binding.ivNoteItemImage.visibility = View.VISIBLE
                holder.binding.ivNoteItemImage.setImageURI(Uri.fromFile(file))
            } else {
                holder.binding.ivNoteItemImage.visibility = View.GONE
                holder.binding.ivNoteItemImage.setImageDrawable(null)
            }
        } else {
            holder.binding.ivNoteItemImage.visibility = View.GONE
            holder.binding.ivNoteItemImage.setImageDrawable(null)
        }

        holder.binding.btnDelete.setOnClickListener {
            MaterialAlertDialogBuilder(holder.itemView.context)
                .setTitle("Hapus Catatan")
                .setMessage("Yakin ingin menghapus catatan ini?")
                .setPositiveButton("Ya") { _, _ -> onDelete(note) }
                .setNegativeButton("Batal", null)
                .show()
        }
    }

    override fun getItemCount(): Int = notes.size
}