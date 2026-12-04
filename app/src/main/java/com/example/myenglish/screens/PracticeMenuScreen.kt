package com.example.myenglish.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.sp
import com.example.myenglish.ActivityHistory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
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

@Composable
fun PracticeMenu(
    name: String,
    studentName: String,
    openWritten: () -> Unit,
    openListening: () -> Unit,
    openSpoken: () -> Unit,
    back: () -> Unit
) {
    val context = LocalContext.current.applicationContext
    val counts by produceState<Map<String, Int>?>(null, studentName, name) {
        value = withContext(Dispatchers.IO) {
            ActivityHistory(context).use { history ->
                runCatching { history.importLegacyQueue() }
                history.counts(studentName, name)
            }
        }
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Header(name, "Practice")

        Spacer(Modifier.height(22.dp))

        PracticeButton(
            "Written practice", counts?.get("Written practice") ?: 0,
            Color(0xFF2E7D32), openWritten
        )

        Spacer(Modifier.height(8.dp))

        PracticeButton(
            "Listening practice", counts?.get("Listening practice") ?: 0,
            Color(0xFF1565C0), openListening
        )

        Spacer(Modifier.height(8.dp))

        PracticeButton(
            "Spoken practice", counts?.get("Spoken practice") ?: 0,
            Color(0xFFC62828), openSpoken
        )

        Spacer(Modifier.height(18.dp))

        ArtButton(
            text = "Back",
            onClick = back,
            modifier = Modifier.fillMaxWidth(0.45f),
            backgroundResId = R.drawable.redbutton
        )
    }
}


@Composable
private fun PracticeButton(label: String, count: Int, color: Color, open: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(0.9f),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        ArtButton(text = label, onClick = open, modifier = Modifier.weight(1f), fontSize = 17)
        val countLabel = "$count completed ${label.lowercase()} sessions"
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(color, CircleShape)
                .semantics { contentDescription = countLabel },
            contentAlignment = Alignment.Center
        ) {
            Text(count.toString(), color = Color.White, fontSize = if (count >= 1000) 10.sp else 15.sp)
        }
    }
}
