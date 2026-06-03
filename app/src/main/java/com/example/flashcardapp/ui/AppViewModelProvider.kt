package com.example.flashcardapp.ui

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.flashcardapp.FlashcardApplication
import com.example.flashcardapp.ui.flashcard.FlashcardViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            FlashcardViewModel(
                flashcardApplication().container.flashcardRepository
            )
        }
    }
}

fun CreationExtras.flashcardApplication(): FlashcardApplication =
    (this[AndroidViewModelFactory.APPLICATION_KEY] as FlashcardApplication)