package com.example.personaldiary.core.repositories.note_repository

import com.example.personaldiary.core.db.dao.NoteDao
import com.example.personaldiary.core.db.dao.TagDao
import com.example.personaldiary.core.model.Note
import javax.inject.Inject

class NoteRepositoryImpl @Inject constructor(val noteDao: NoteDao, val tagDao: TagDao) : NoteRepository {
    override suspend fun saveNote(note: Note) {
        try {
            noteDao.saveNote(note)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

}