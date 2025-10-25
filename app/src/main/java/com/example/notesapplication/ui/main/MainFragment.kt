package com.example.notesapplication.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.notesapplication.App
import com.example.notesapplication.R

import com.example.notesapplication.adapter.NotesAdapter
import com.example.notesapplication.adapter.OnBoardAdapter
import com.example.notesapplication.data.models.NotesModel
import com.example.notesapplication.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    private lateinit var binding: FragmentMainBinding
    private val notesAdapter = NotesAdapter()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        observeNotes()
        setupListener()
    }

    private fun initView() {
        binding.rvNotes.adapter = notesAdapter
    }

    private fun observeNotes() {
        App.db.dao().getNotes().observe(viewLifecycleOwner) { notes ->
            notesAdapter.setNotes(notes)
        }
    }

    private fun setupListener() {
        binding.btnCreate.setOnClickListener {
            findNavController().navigate(R.id.createNotesFragment)
        }
    }
}
