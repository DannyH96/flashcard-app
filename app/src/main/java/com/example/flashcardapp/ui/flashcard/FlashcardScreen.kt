package com.example.flashcardapp.ui.flashcard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flashcardapp.ui.AppViewModelProvider
import com.example.flashcardapp.ui.theme.FlashcardAppTheme


@Composable
fun FlashcardScreen(
    modifier: Modifier = Modifier,
    flashcardViewModel: FlashcardViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val flashcardUiState by flashcardViewModel.uiState.collectAsState()
    val flashcards by flashcardViewModel.flashcardListUiState.collectAsState()

    FlashcardList(
        flashcards = flashcards,
        onToggle = { flashcardViewModel.toggleFlashcardInList(it) },
        modifier = modifier,
    )


/*    FlashcardBody(
        flashcard = flashcardUiState.flashcardDetails,
        showFront = flashcardUiState.showFront,
        onToggle = { flashcardViewModel.turnFlashcard() },
        modifier = modifier
    )*/
}

@Composable
fun FlashcardBody(
    flashcard: FlashcardDetails,
    showFront: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 32.dp, vertical = 2.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            ),
            border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
            elevation = CardDefaults.cardElevation(16.dp),
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxSize()
                .clickable(onClick = onToggle)
        ) {
            FlashcardText(flashcard, showFront, modifier)
        }
    }
}

@Composable
fun FlashcardList(
    flashcards: List<FlashcardUiState>,
    onToggle: (FlashcardDetails) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn {
        items(flashcards) { flashcard ->
            FlashcardBody(
                flashcard = flashcard.flashcardDetails,
                showFront = flashcard.showFront,
                onToggle = { onToggle(flashcard.flashcardDetails) },
                modifier = modifier.padding(vertical = 8.dp, horizontal = 16.dp),
            )
        }
    }
}

@Composable
fun FlashcardText(flashcard: FlashcardDetails, showFront: Boolean, modifier: Modifier) {
    if (showFront) {
        Text(
            text = flashcard.frontText,
            modifier = modifier
        )
        return
    }
    Text(
        text = flashcard.backText,
        modifier = modifier
    )
}

@Preview(
    showBackground = true,
    backgroundColor = 0xFFFFFFFF,
    widthDp = 320,
    heightDp = 100,
)
@Composable
fun FlashcardBodyPreview() {
    FlashcardAppTheme {
        var showFront by rememberSaveable { mutableStateOf(true) }
        FlashcardBody(
            flashcard = FlashcardDetails(frontText = "Hello", backText = "Hallo"),
            showFront = showFront,
            onToggle = { showFront = !showFront },
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 16.dp)
        )
    }
}

@Preview
@Composable
fun FlashcardListPreview() {
    var flashcards by rememberSaveable {
        mutableStateOf(List(10) { i ->
            FlashcardUiState(
                FlashcardDetails(
                    id = i,
                    frontText = "Front $i",
                    backText = "BACK $i!",
                ),
                showFront = true
            )
        })
    }

    FlashcardAppTheme {
        FlashcardList(
            flashcards = flashcards,
            onToggle = {clickedCard ->
                flashcards = flashcards.map { card ->
                    if (card.flashcardDetails.id == clickedCard.id) {
                        card.copy(showFront = !card.showFront)
                    } else {
                        card
                    }
                }
            },
            modifier = Modifier
        )
    }
}
