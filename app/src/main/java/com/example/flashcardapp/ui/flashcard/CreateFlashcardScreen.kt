package com.example.flashcardapp.ui.flashcard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.MaterialTheme.shapes
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flashcardapp.ui.AppViewModelProvider
import com.example.flashcardapp.ui.flashcard.CreateFlashcardLayout
import com.example.flashcardapp.ui.theme.FlashcardAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun CreateFlashcardScreen(
    modifier: Modifier = Modifier,
    flashcardViewModel: FlashcardViewModel = viewModel(factory = AppViewModelProvider.Factory),
) {
    val flashcardUiState by flashcardViewModel.uiState.collectAsState()
    val flashcardDetails = flashcardUiState.flashcardDetails
    val coroutineScope: CoroutineScope = rememberCoroutineScope()

    CreateFlashcardLayout(
        flashcardDetails = flashcardDetails,
        onUserInputChange = flashcardViewModel::updateUiState,
        onKeyboardDone = { },
        onSaveClick = {
            coroutineScope.launch {
                flashcardViewModel.saveFlashcard()
            }
        },
        modifier = modifier.padding(horizontal = 32.dp)

    )
}

@Composable
fun CreateFlashcardLayout(
    flashcardDetails: FlashcardDetails,
    onUserInputChange: (FlashcardDetails) -> Unit,
    onKeyboardDone: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = flashcardDetails.frontText,
            onValueChange = { onUserInputChange(flashcardDetails.copy(frontText = it)) },
            shape = shapes.large,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorScheme.background,
                focusedTextColor = colorScheme.onTertiaryContainer,
                focusedLabelColor = colorScheme.outline, // missingColor
                focusedIndicatorColor = colorScheme.outline,
                focusedPlaceholderColor = colorScheme.onTertiaryContainer,
                cursorColor = colorScheme.onTertiaryContainer,

                unfocusedContainerColor = Color(0x25FFEE58),
                unfocusedTextColor = colorScheme.onTertiaryContainer,
                unfocusedLabelColor = colorScheme.outline, // missingColor
                unfocusedIndicatorColor = colorScheme.onTertiaryContainer,
                unfocusedPlaceholderColor = colorScheme.onTertiaryContainer,

                /*unfocusedTextColor = colorScheme.tertiaryContainer,*/
            ),
            label = { Text("Front Text") },
            placeholder = { Text("Enter front text") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { onKeyboardDone() }
            ),
        )
        OutlinedTextField(
            value = flashcardDetails.backText,
            onValueChange = { onUserInputChange(flashcardDetails.copy(backText = it)) },
            label = { Text("Back Text") },
            shape = shapes.large,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = colorScheme.background,
                focusedTextColor = colorScheme.onTertiaryContainer,
                focusedLabelColor = colorScheme.outline, // missingColor
                focusedIndicatorColor = colorScheme.outline,
                focusedPlaceholderColor = colorScheme.onTertiaryContainer,
                cursorColor = colorScheme.onTertiaryContainer,

                unfocusedContainerColor = Color(0x25FFEE58),
                unfocusedTextColor = colorScheme.onTertiaryContainer,
                unfocusedLabelColor = colorScheme.outline, // missingColor
                unfocusedIndicatorColor = colorScheme.onTertiaryContainer,
                unfocusedPlaceholderColor = colorScheme.onTertiaryContainer,

                /*unfocusedTextColor = colorScheme.tertiaryContainer,*/
            ),
            placeholder = { Text("Enter back text") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { onKeyboardDone() }
            )
        )
        Button(
            onClick = onSaveClick,
            content = {
                Text(text = "Save")
            },
            colors = ButtonColors(
                containerColor = colorScheme.tertiaryContainer,
                contentColor = colorScheme.onTertiaryContainer,
                disabledContainerColor = colorScheme.tertiaryContainer,
                disabledContentColor = colorScheme.tertiaryContainer,
            ),
            border = BorderStroke(width = 1.dp, color = MaterialTheme.colorScheme.outline),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun CreateFlashcardScreenPreview() {
    var flashcardDetails by remember { mutableStateOf(FlashcardDetails()) }

    FlashcardAppTheme {
        CreateFlashcardLayout(
            flashcardDetails = FlashcardDetails(
                    frontText = flashcardDetails.frontText,
                    backText = flashcardDetails.backText,
            ),
            onUserInputChange = { flashcardDetails = it },
            onSaveClick = {},
            onKeyboardDone = {},
        )
    }
}
