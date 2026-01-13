package com.example.personaldiary.core.db

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.personaldiary.core.db.dao.NoteDao
import com.example.personaldiary.core.db.dao.TagDao
import com.example.personaldiary.core.model.Note
import com.example.personaldiary.core.model.Tag

@Database(
    entities = [Tag::class, Note::class],
    version = 2,
    exportSchema = true,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
    abstract fun tagDao(): TagDao
}