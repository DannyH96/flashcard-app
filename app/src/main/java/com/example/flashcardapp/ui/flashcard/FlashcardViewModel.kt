package com.example.flashcardapp.ui.flashcard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardapp.data.FlashcardRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class FlashcardViewModel(private val flashcardRepository: FlashcardRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(FlashcardUiState())
    val uiState: StateFlow<FlashcardUiState> = _uiState.asStateFlow()

    private val _flippedCardIds = MutableStateFlow<Set<Int>>(emptySet())

    val flashcardListUiState: StateFlow<List<FlashcardUiState>> =
        flashcardRepository.getAllFlashcardsStream()
            .combine(_flippedCardIds) { flashcards, flippedIds ->
                flashcards.map { flashcard ->
                    flashcard.toFlashcardUiState(showFront = !flippedIds.contains(flashcard.id))
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun turnFlashcard() {
        _uiState.update { currentCard ->
            currentCard.copy(
                showFront = !currentCard.showFront
            )
        }
    }

    fun toggleFlashcardInList(flashcard: FlashcardDetails) {
        _flippedCardIds.update { set ->
            if (flashcard.id in set) set - flashcard.id else set + flashcard.id
        }
    }

    fun validateInput(flashcardDetails: FlashcardDetails = _uiState.value.flashcardDetails): Boolean {
        return with(flashcardDetails) {
            frontText.isNotBlank() && backText.isNotBlank()
        }
    }

    fun updateUiState(flashcardDetails: FlashcardDetails) {
        _uiState.update { currentUiState ->
            currentUiState.copy(
                flashcardDetails = flashcardDetails
            )
        }
    }

    suspend fun saveFlashcard() {
        if (validateInput()) {
            flashcardRepository.insertFlashcard(_uiState.value.flashcardDetails.toFlashcard())
        }
    }
}


