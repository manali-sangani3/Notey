package com.example.notey.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    // Define methods for various DB Ops

    // suspend: used in coroutines to perform
    // asynchronous ops without blocking Main Thread
    @Insert
    suspend fun insert(note: Note)


    @Query("SELECT * FROM notes_table")
    fun getAllNotes(): LiveData<List<Note>>

}