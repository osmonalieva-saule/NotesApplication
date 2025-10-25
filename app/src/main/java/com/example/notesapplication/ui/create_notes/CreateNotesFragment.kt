package com.example.notesapplication.ui.create_notes

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.notesapplication.App
import com.example.notesapplication.R
import com.example.notesapplication.data.models.NotesModel
import com.example.notesapplication.databinding.FragmentCreateBinding
import com.example.notesapplication.databinding.FragmentMainBinding
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class CreateNotesFragment : Fragment() {

    private lateinit var binding: FragmentCreateBinding
    private var selectedColor: Int = 0xFF1E1E1E.toInt()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCreateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentDateTime = LocalDateTime.now()
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
        val formattedDateTime = currentDateTime.format(formatter)
        binding.tvDate.text = formattedDateTime

        binding.btnMenu.setOnClickListener {
            binding.colorPickerContainer.visibility =
                if (binding.colorPickerContainer.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }

        for (i in 0 until binding.colorGrid.childCount) {
            val colorView = binding.colorGrid.getChildAt(i)
            colorView.setOnClickListener {
                val color = (colorView.background as ColorDrawable).color
                selectedColor = color
                binding.mainLayout.setBackgroundColor(color)
                binding.colorPickerContainer.visibility = View.GONE
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val desc = binding.etDesc.text.toString().trim()

            if (title.isNotEmpty() || desc.isNotEmpty()) {
                val note = NotesModel(
                    title = title,
                    desc = desc,
                    date = formattedDateTime,
                    color = selectedColor
                )
                App.db.dao().addNotes(note)
            }

            findNavController().navigateUp()
        }
    }
}
