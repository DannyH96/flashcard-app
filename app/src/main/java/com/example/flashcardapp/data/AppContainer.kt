package com.example.flashcardapp.data

import android.content.Context

interface AppContainer {
    val flashcardRepository: FlashcardRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val flashcardRepository: FlashcardRepository by lazy {
        OfflineFlashcardRepository(FlashcardDatabase.getDatabase(context).flashcardDao())
    }
}