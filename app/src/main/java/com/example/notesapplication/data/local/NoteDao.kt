package com.example.notesapplication.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.notesapplication.data.models.NotesModel

@Dao
interface NoteDao {

    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getNotes(): androidx.lifecycle.LiveData<List<NotesModel>>

    @Insert
    fun addNotes(note: NotesModel)

    @Delete
    fun deleteNotes(note: NotesModel)
}