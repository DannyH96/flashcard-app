package com.example.flashcardapp.ui.screens

import androidx.compose.runtime.Composable
import com.example.flashcardapp.ui.flashcard.FlashcardDetails

data class FlashCardList (
    val flashcards: List<FlashcardDetails>
)

@Composable
fun FlashCardList(
    list: FlashCardList
) {
//    LazyColumn() {
//        items(
//            items = list,
//        ) { flashcard ->
//            Flashcard(
//                frontText =
//            )
//        }
//    }
}