package com.example.notesapplication.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.notesapplication.data.models.NotesModel

@Database(entities = [NotesModel:: class], version = 1)

abstract class AppDatabase : RoomDatabase(){
    abstract fun dao(): NoteDao

}