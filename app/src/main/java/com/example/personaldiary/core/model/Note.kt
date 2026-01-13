package com.example.personaldiary.core.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val body: String = "",
    @ColumnInfo(name = "title", defaultValue = "")
    val title: String,
    val tagIds: List<Int> = emptyList(),
    val createdAt: Date,
    val updateAt: Date
)
