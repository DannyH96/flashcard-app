package com.example.flashcardapp.data

import kotlinx.coroutines.flow.Flow

interface FlashcardRepository {
    fun getAllFlashcardsStream(): Flow<List<Flashcard>>

    fun getFlashcardStream(id: Int): Flow<Flashcard?>

    suspend fun insertFlashcard(flashcard: Flashcard)

    suspend fun deleteFlashcard(flashcard: Flashcard)

    suspend fun updateFlashcard(flashcard: Flashcard)
}