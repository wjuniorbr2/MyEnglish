package com.example.myenglish.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myenglish.R
import com.example.myenglish.components.ArtButton
import com.example.myenglish.components.Header
import com.example.myenglish.components.StrokeGlowTitle

@Composable
fun ListeningHomeworkChoiceScreen(
    listening1Done: Boolean,
    listening2Done: Boolean,
    openListening1: () -> Unit,
    openListening2: () -> Unit,
    back: () -> Unit
) {

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .padding(16.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.Center
    ) {

        Header("Lesson 9")

        Spacer(Modifier.height(18.dp))

        StrokeGlowTitle(
            "Choose listening homework",
            fontSize = 22
        )

        Spacer(Modifier.height(18.dp))

        ArtButton(
            text =
                if (listening1Done)
                    "Listening 1  ✓"
                else
                    "Listening 1",
            onClick = openListening1,
            modifier =
                Modifier.fillMaxWidth(0.72f)
        )

        Spacer(Modifier.height(10.dp))

        ArtButton(
            text =
                if (listening2Done)
                    "Listening 2  ✓"
                else
                    "Listening 2",
            onClick = openListening2,
            modifier =
                Modifier.fillMaxWidth(0.72f)
        )

        Spacer(Modifier.height(24.dp))

        ArtButton(
            text = "Back",
            onClick = back,
            modifier =
                Modifier.fillMaxWidth(0.45f),
            backgroundResId =
                R.drawable.redbutton
        )
    }
}