package com.example.flashcardapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

const val tbNameFlashcard: String = "flashcard"

@Entity(tableName = tbNameFlashcard)
data class Flashcard(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val frontText: String,
    val backText: String,
)