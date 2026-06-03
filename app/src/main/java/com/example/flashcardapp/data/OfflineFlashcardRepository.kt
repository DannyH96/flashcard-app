package com.example.flashcardapp.data

import kotlinx.coroutines.flow.Flow

class OfflineFlashcardRepository(private val flashcardDao: FlashcardDao) : FlashcardRepository {
    override fun getAllFlashcardsStream(): Flow<List<Flashcard>> = flashcardDao.getAllFlashcards()

    override fun getFlashcardStream(id: Int): Flow<Flashcard?> = flashcardDao.getFlashcard(id)

    override suspend fun insertFlashcard(flashcard: Flashcard) = flashcardDao.insert(flashcard)

    override suspend fun deleteFlashcard(flashcard: Flashcard) = flashcardDao.delete(flashcard)

    override suspend fun updateFlashcard(flashcard: Flashcard) = flashcardDao.update(flashcard)
}