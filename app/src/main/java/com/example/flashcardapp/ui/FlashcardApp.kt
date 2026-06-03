package com.example.flashcardapp.ui

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFromBaseline
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.flashcardapp.ui.flashcard.CreateFlashcardScreen
import com.example.flashcardapp.ui.flashcard.FlashcardScreen

@RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
@Composable
fun FlashcardApp(modifier: Modifier = Modifier) {
    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding)
        ) {
            Text(
                text = "Create new Flashcards",
                fontWeight = FontWeight(500),
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .paddingFromBaseline(32.dp)
            )
            CreateFlashcardScreen(
                modifier = modifier
            )
            Text(
                text = "Flashcards",
                fontWeight = FontWeight(500),
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 8.dp)
                    .paddingFromBaseline(32.dp)
            )
            FlashcardScreen()
        }
    }
}
