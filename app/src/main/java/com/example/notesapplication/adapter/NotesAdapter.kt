package com.example.notesapplication.adapter

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.notesapplication.App
import com.example.notesapplication.data.models.NotesModel
import com.example.notesapplication.databinding.ItemNotesBinding

class NotesAdapter : RecyclerView.Adapter<NotesAdapter.NotesViewHolder>() {

    private val notesList = arrayListOf<NotesModel>()

    fun setNotes(notes: List<NotesModel>) {
        notesList.clear()
        notesList.addAll(notes)
        notifyDataSetChanged()
    }

    fun currentList(): List<NotesModel> = notesList

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotesViewHolder {
        val binding = ItemNotesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NotesViewHolder(binding)
    }

    override fun getItemCount(): Int = notesList.size

    override fun onBindViewHolder(holder: NotesViewHolder, position: Int) {
        holder.onBind(notesList[position])
    }

    inner class NotesViewHolder(private val binding: ItemNotesBinding) : RecyclerView.ViewHolder(binding.root) {
        fun onBind(notesModel: NotesModel) {
            binding.tvTitle.text = notesModel.title
            binding.tvDes.text = notesModel.desc
            binding.tvDate.text = notesModel.date
            binding.root.setOnLongClickListener {
                AlertDialog.Builder(binding.root.context)
                    .setTitle("Удалить заметку?")
                    .setMessage("Вы уверены, что хотите удалить эту заметку?")
                    .setPositiveButton("Удалить") { _, _ ->
                        App.db.dao().deleteNotes(notesModel)
                        Toast.makeText(binding.root.context, "Заметка удалена", Toast.LENGTH_SHORT).show()
                    }
                    .setNegativeButton("Отмена", null)
                    .show()
                true
            }
        }
    }
}