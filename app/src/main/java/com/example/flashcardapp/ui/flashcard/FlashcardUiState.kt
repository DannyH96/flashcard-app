package com.example.flashcardapp.ui.flashcard

import com.example.flashcardapp.data.Flashcard

data class  FlashcardListUiState(
    val flashcardUiStates: List<FlashcardUiState>
)

data class FlashcardUiState(
    val flashcardDetails: FlashcardDetails = FlashcardDetails(),
    val showFront: Boolean = true
)


data class FlashcardDetails(
    val id: Int = 0,
    val frontText: String = "",
    val backText: String = "",
)

fun FlashcardDetails.toFlashcard(): Flashcard = Flashcard(
    id = id,
    frontText = frontText,
    backText = backText,
)


fun Flashcard.toFlashcardDetails(): FlashcardDetails = FlashcardDetails(
    id = id,
    frontText = frontText,
    backText = backText,
)

fun Flashcard.toFlashcardUiState(showFront: Boolean): FlashcardUiState =
    FlashcardUiState(
        flashcardDetails = this.toFlashcardDetails(),
        showFront = showFront,
    )





