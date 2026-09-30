package com.example.myenglish.screens

import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.myenglish.R
import com.example.myenglish.components.ArtButton
import com.example.myenglish.data.BookAudioItem
import com.example.myenglish.data.BookLessonData
import com.example.myenglish.data.Lesson1BookData
import com.example.myenglish.data.Lesson2BookData
import com.example.myenglish.data.Lesson3BookData
import com.example.myenglish.data.Lesson4BookData
import com.example.myenglish.data.Lesson5BookData
import com.example.myenglish.data.Lesson6BookData
import com.example.myenglish.data.Lesson7BookData
import com.example.myenglish.data.Lesson8BookData
import com.example.myenglish.data.Lesson9BookData
import com.example.myenglish.data.Lesson10BookData
import java.util.Locale

private val frameOuterColor = Color(0xFF0D3D7A)
private val frameInnerColor = Color(0xFF2E75C9)
private val darkPanelColor = Color(0xAA111111)

@Composable
fun BookScreen(
    lessonName: String,
    back: () -> Unit
) {
    val bookData: BookLessonData = when (lessonName) {
        "Lesson 2" -> Lesson2BookData
        "Lesson 3" -> Lesson3BookData
        "Lesson 4" -> Lesson4BookData
        "Lesson 5" -> Lesson5BookData
        "Lesson 6" -> Lesson6BookData
        "Lesson 7" -> Lesson7BookData
        "Lesson 8" -> Lesson8BookData
        "Lesson 9" -> Lesson9BookData
        "Lesson 10" -> Lesson10BookData
        else -> Lesson1BookData
    }

    val lessonNumber = lessonName.removePrefix("Lesson ").toIntOrNull()
    val useBasicNumberSection =
        lessonNumber != null &&
        lessonNumber in 5..8

    val useAdvancedNumberSection =
        lessonNumber != null &&
        lessonNumber in 9..10

    val useNumberSection =
        useBasicNumberSection ||
        useAdvancedNumberSection
    val numberItems = remember {
        arrayOf(
            BookAudioItem("1", "One", 0, 0, 0, true),
            BookAudioItem("2", "Two", 0, 0, 0, true),
            BookAudioItem("3", "Three", 0, 0, 0, true),
            BookAudioItem("4", "Four", 0, 0, 0, true),
            BookAudioItem("5", "Five", 0, 0, 0, true),
            BookAudioItem("6", "Six", 0, 0, 0, true),
            BookAudioItem("7", "Seven", 0, 0, 0, true),
            BookAudioItem("8", "Eight", 0, 0, 0, true),
            BookAudioItem("9", "Nine", 0, 0, 0, true),
            BookAudioItem("10", "Ten", 0, 0, 0, true),
            BookAudioItem("11", "Eleven", 0, 0, 0, true),
            BookAudioItem("12", "Twelve", 0, 0, 0, true),
            BookAudioItem("13", "Thirteen", 0, 0, 0, true),
            BookAudioItem("14", "Fourteen", 0, 0, 0, true),
            BookAudioItem("15", "Fifteen", 0, 0, 0, true),
            BookAudioItem("16", "Sixteen", 0, 0, 0, true),
            BookAudioItem("17", "Seventeen", 0, 0, 0, true),
            BookAudioItem("18", "Eighteen", 0, 0, 0, true),
            BookAudioItem("19", "Nineteen", 0, 0, 0, true),
            BookAudioItem("20", "Twenty", 0, 0, 0, true)
        )
    }
    val advancedNumberItems = remember {
        arrayOf(
            BookAudioItem("20", "Twenty", 0, 0, 0, true),
            BookAudioItem("30", "Thirty", 0, 0, 0, true),
            BookAudioItem("40", "Forty", 0, 0, 0, true),
            BookAudioItem("50", "Fifty", 0, 0, 0, true),
            BookAudioItem("60", "Sixty", 0, 0, 0, true),
            BookAudioItem("70", "Seventy", 0, 0, 0, true),
            BookAudioItem("80", "Eighty", 0, 0, 0, true),
            BookAudioItem("90", "Ninety", 0, 0, 0, true),

            BookAudioItem(
                "100",
                "One hundred",
                0, 0, 0, true
            ),

            BookAudioItem(
                "120",
                "One hundred and twenty",
                0, 0, 0, true
            ),

            BookAudioItem(
                "1100",
                "Eleven hundred",
                0, 0, 0, true
            ),

            BookAudioItem(
                "4500",
                "Forty-five hundred",
                0, 0, 0, true
            ),

            BookAudioItem(
                "1,000",
                "One thousand",
                0, 0, 0, true
            ),

            BookAudioItem(
                "10,000",
                "Ten thousand",
                0, 0, 0, true
            ),

            BookAudioItem(
                "100,000",
                "One hundred thousand",
                0, 0, 0, true
            ),

            BookAudioItem(
                "1,000,000",
                "One million",
                0, 0, 0, true
            ),

            BookAudioItem(
                "1,000,000,000",
                "One billion",
                0, 0, 0, true
            ),

            BookAudioItem(
                "1,000,000,000,000",
                "One trillion",
                0, 0, 0, true
            )
        )
    }
    val bottomTitle = if (useNumberSection) {
        BookAudioItem("NUMBERS", "", 0, 0, 0, true)
    } else {
        bookData.alphabetTitle
    }
    val bottomItems = when {
        useAdvancedNumberSection ->
            advancedNumberItems

        useBasicNumberSection ->
            numberItems

        else ->
            bookData.alphabet
    }

    val context = LocalContext.current
    val handler = remember { Handler(Looper.getMainLooper()) }
    val playerRef = remember { arrayOf<MediaPlayer?>(null) }
    var showGrammarInfo by rememberSaveable(lessonName) { mutableStateOf(false) }
    var ttsReady by remember { mutableStateOf(false) }
    val textToSpeech = remember {
        TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) ttsReady = true
        }
    }

    LaunchedEffect(ttsReady) {
        if (ttsReady) {
            val result = textToSpeech.setLanguage(Locale.US)
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED
            textToSpeech.setSpeechRate(0.85f)
        }
    }

    fun stop() {
        handler.removeCallbacksAndMessages(null)
        try { playerRef[0]?.stop() } catch (_: Exception) { }
        try { playerRef[0]?.release() } catch (_: Exception) { }
        playerRef[0] = null
        textToSpeech.stop()
    }

    fun speakText(
        text: String,
        queueMode: Int = TextToSpeech.QUEUE_FLUSH,
        utteranceId: String = "book_tts"
    ) {
        if (!ttsReady || text.isBlank()) return

        textToSpeech.speak(
            text,
            queueMode,
            null,
            utteranceId
        )
    }

    fun speakBookText(
        text: String,
        queueMode: Int = TextToSpeech.QUEUE_FLUSH,
        utteranceId: String = "book_tts"
    ) {
        if (!ttsReady || text.isBlank()) return

        val parts =
            text
                .split(Regex("\\s*/\\s*"))
                .map { it.trim() }
                .filter { it.isNotBlank() }

        if (parts.size <= 1) {
            speakText(
                text,
                queueMode,
                utteranceId
            )
            return
        }

        parts.forEachIndexed { index, part ->

            speakText(
                part,
                if (index == 0)
                    queueMode
                else
                    TextToSpeech.QUEUE_ADD,
                "${utteranceId}_part_$index"
            )

            if (index < parts.lastIndex) {
                textToSpeech.playSilentUtterance(
                    1000L,
                    TextToSpeech.QUEUE_ADD,
                    "${utteranceId}_pause_$index"
                )
            }
        }
    }

    fun playSegment(item: BookAudioItem) {
        stop()
        if (item.audioResId == 0) {
            speakBookText(
                item.ttsText ?: item.english,
                TextToSpeech.QUEUE_FLUSH,
                "book_${item.english}"
            )
            return
        }
        val currentPlayer = MediaPlayer.create(context, item.audioResId) ?: return
        playerRef[0] = currentPlayer
        currentPlayer.setVolume(1f, 1f)

        val isAlphabetItem = item.audioResId == bookData.alphabetAudioResId && item.english != "THE ALPHABET"
        val beforeBuffer = when {
            item.useExactTiming -> 0
            isAlphabetItem -> 90
            else -> 260
        }
        val afterBuffer = when {
            item.useExactTiming -> 0
            isAlphabetItem -> 230
            else -> 760
        }
        val bufferedStart = (item.startMs - beforeBuffer).coerceAtLeast(0)
        val duration = (item.endMs - item.startMs + beforeBuffer + afterBuffer).coerceAtLeast(350)

        currentPlayer.seekTo(bufferedStart)
        currentPlayer.start()
        handler.postDelayed({ if (playerRef[0] == currentPlayer) stop() }, duration.toLong())
    }

    fun playFull(resId: Int) {
        stop()
        if (resId == 0) {
            val chunks = mutableListOf<String>()
            chunks.add(bookData.title.english)
            chunks.add(bookData.verbsTitle.english)
            bookData.verbs.forEach { chunks.add(it.ttsText ?: it.english) }
            chunks.add(bookData.vocabularyTitle.english)
            bookData.vocabulary.forEach {
                chunks.add(it.ttsText ?: it.english)
            }

            if (lessonName == "Lesson 7") {

                chunks.add("ADJECTIVES")

                Lesson7BookData.adjectives.forEach {
                    chunks.add(it.ttsText ?: it.english)
                }

                chunks.add("ADVERBS")

                Lesson7BookData.adverbs.forEach {
                    chunks.add(it.ttsText ?: it.english)
                }
            }
            chunks.add(bookData.expressionsTitle.english)
            when (lessonName) {

                "Lesson 8" -> {
                    chunks.add("ADJECTIVES")
                    Lesson8BookData.adjectives.forEach {
                        chunks.add(it.ttsText ?: it.english)
                    }

                    chunks.add("INTERROGATIVE PRONOUNS")
                    Lesson8BookData.interrogativePronouns.forEach {
                        chunks.add(it.ttsText ?: it.english)
                    }
                }

                "Lesson 9" -> {
                    chunks.add("ADJECTIVES")
                    Lesson9BookData.adjectives.forEach {
                        chunks.add(it.ttsText ?: it.english)
                    }
                }

                "Lesson 10" -> {
                    chunks.add("DEMONSTRATIVE PRONOUNS")
                    Lesson10BookData.demonstrativePronouns.forEach {
                        chunks.add(it.ttsText ?: it.english)
                    }

                    chunks.add("ADJECTIVES")
                    Lesson10BookData.adjectives.forEach {
                        chunks.add(it.ttsText ?: it.english)
                    }
                }
            }
            bookData.expressions.forEach { chunks.add(it.ttsText ?: it.english) }
            chunks.add(bookData.grammarTitle.english)

            if (lessonName == "Lesson 7") {
                Lesson7BookData.grammarWords.forEach {
                    chunks.add(it.ttsText ?: it.english)
                }
            }

            bookData.grammarSentences.forEach {
                chunks.add(it.ttsText ?: it.english)
            }
            chunks.forEachIndexed { index, text ->
                speakBookText(
                    text,
                    if (index == 0)
                        TextToSpeech.QUEUE_FLUSH
                    else
                        TextToSpeech.QUEUE_ADD,
                    "book_all_$index"
                )

                val pauseMs = when {
                    text.length <= 4 -> 1500L
                    text.length <= 14 -> 2300L
                    text.length <= 30 -> 3300L
                    else -> 4600L
                }

                textToSpeech.playSilentUtterance(
                    pauseMs,
                    TextToSpeech.QUEUE_ADD,
                    "book_pause_$index"
                )
            }
            return
        }
        val currentPlayer = MediaPlayer.create(context, resId) ?: return
        playerRef[0] = currentPlayer
        currentPlayer.setVolume(1f, 1f)
        currentPlayer.start()
        currentPlayer.setOnCompletionListener { stop() }
    }

    fun playBottomItem(item: BookAudioItem) {
        if (useNumberSection) {
            stop()
            speakText(item.translation, TextToSpeech.QUEUE_FLUSH, "book_number_${item.english}")
        } else {
            playSegment(item)
        }
    }

    fun playBottomSection() {
        if (!useNumberSection && bookData.alphabetAudioResId != 0) {
            playFull(bookData.alphabetAudioResId)
            return
        }
        if (!ttsReady) return

        stop()
        bottomItems.forEachIndexed { index, item ->
            val spokenText = if (useNumberSection) item.translation else item.english
            speakText(
                spokenText,
                if (index == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD,
                "book_bottom_$index"
            )
            textToSpeech.playSilentUtterance(
                700L,
                TextToSpeech.QUEUE_ADD,
                "book_bottom_pause_$index"
            )
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            stop()
            textToSpeech.shutdown()
        }
    }

    Box(Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.screenbg),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .blur(7.dp),
            contentScale = ContentScale.Crop
        )

        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.width(68.dp))
                AudioTitle(bookData.title) { playSegment(bookData.title) }
                ArtButton(
                    text = "▶ All",
                    onClick = { playFull(bookData.bookAudioResId) },
                    modifier = Modifier.width(86.dp),
                    heightDp = 46,
                    fontSize = 14
                )
            }

            Spacer(Modifier.height(10.dp))

            FramedSection {
                SectionTitle(bookData.verbsTitle) { playSegment(bookData.verbsTitle) }
                WordGrid(bookData.verbs, if (lessonName == "Lesson 6") 2 else 3, ::playSegment)
            }

            if (lessonName == "Lesson 7") {

                FramedSection {

                    SectionTitle(
                        bookData.vocabularyTitle
                    ) {
                        playSegment(
                            bookData.vocabularyTitle
                        )
                    }


                    SectionTitle(
                        BookAudioItem(
                            "NOUNS",
                            "",
                            0, 0, 0, true
                        )
                    ) {
                        speakBookText("NOUNS")
                    }

                    WordGrid(
                        Lesson7BookData.nouns,
                        3,
                        ::playSegment
                    )


                    Spacer(
                        Modifier.height(10.dp)
                    )


                    SectionTitle(
                        BookAudioItem(
                            "ADJECTIVES",
                            "",
                            0, 0, 0, true
                        )
                    ) {
                        speakBookText("ADJECTIVES")
                    }

                    WordGrid(
                        Lesson7BookData.adjectives,
                        3,
                        ::playSegment
                    )


                    Spacer(
                        Modifier.height(10.dp)
                    )


                    SectionTitle(
                        BookAudioItem(
                            "ADVERBS",
                            "",
                            0, 0, 0, true
                        )
                    ) {
                        speakBookText("ADVERBS")
                    }

                    WordGrid(
                        Lesson7BookData.adverbs,
                        2,
                        ::playSegment
                    )
                }

            } else {

                FramedSection {

                    SectionTitle(
                        bookData.vocabularyTitle
                    ) {
                        playSegment(
                            bookData.vocabularyTitle
                        )
                    }

                    WordGrid(
                        bookData.vocabulary,
                        3,
                        ::playSegment
                    )
                }
            }

            when (lessonName) {

                "Lesson 8" -> {

                    FramedSection {
                        SectionTitle(
                            BookAudioItem(
                                "ADJECTIVES",
                                "",
                                0, 0, 0, true
                            )
                        ) {
                            speakBookText("ADJECTIVES")
                        }

                        WordGrid(
                            Lesson8BookData.adjectives,
                            3,
                            ::playSegment
                        )
                    }

                    FramedSection {
                        SectionTitle(
                            BookAudioItem(
                                "INTERROGATIVE PRONOUNS",
                                "",
                                0, 0, 0, true
                            )
                        ) {
                            speakBookText(
                                "INTERROGATIVE PRONOUNS"
                            )
                        }

                        WordGrid(
                            Lesson8BookData.interrogativePronouns,
                            2,
                            ::playSegment
                        )
                    }
                }


                "Lesson 9" -> {

                    FramedSection {
                        SectionTitle(
                            BookAudioItem(
                                "ADJECTIVES",
                                "",
                                0, 0, 0, true
                            )
                        ) {
                            speakBookText("ADJECTIVES")
                        }

                        WordGrid(
                            Lesson9BookData.adjectives,
                            3,
                            ::playSegment
                        )
                    }
                }


                "Lesson 10" -> {

                    FramedSection {
                        SectionTitle(
                            BookAudioItem(
                                "DEMONSTRATIVE PRONOUNS",
                                "",
                                0, 0, 0, true
                            )
                        ) {
                            speakBookText(
                                "DEMONSTRATIVE PRONOUNS"
                            )
                        }

                        WordGrid(
                            Lesson10BookData.demonstrativePronouns,
                            2,
                            ::playSegment
                        )
                    }

                    FramedSection {
                        SectionTitle(
                            BookAudioItem(
                                "ADJECTIVES",
                                "",
                                0, 0, 0, true
                            )
                        ) {
                            speakBookText("ADJECTIVES")
                        }

                        WordGrid(
                            Lesson10BookData.adjectives,
                            3,
                            ::playSegment
                        )
                    }
                }
            }
            FramedSection {
                SectionTitle(bookData.expressionsTitle) { playSegment(bookData.expressionsTitle) }
                WordGrid(bookData.expressions, 2, ::playSegment)
            }

            FramedSection {
                SectionTitle(bookData.grammarTitle) {
                    showGrammarInfo = true
                    playSegment(bookData.grammarTitle)
                }

                if (bookData.grammarNoteText.isNotBlank()) {
                    Text(
                        text = bookData.grammarNoteText,
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 5.dp, bottom = 3.dp)
                    )
                }

                if (lessonName == "Lesson 7") {

                    WordGrid(
                        Lesson7BookData.grammarWords,
                        3,
                        ::playSegment
                    )

                    Spacer(
                        Modifier.height(8.dp)
                    )
                }

                WordGrid(
                    bookData.grammarSentences,
                    2,
                    ::playSegment
                )
            }

            Row(
                Modifier.fillMaxWidth().padding(top = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(darkPanelColor, RoundedCornerShape(12.dp))
                        .border(4.dp, frameOuterColor, RoundedCornerShape(12.dp))
                        .padding(3.dp)
                        .border(2.dp, frameInnerColor, RoundedCornerShape(10.dp))
                        .clickable { playSegment(bottomTitle) }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = if (useNumberSection) "NUMBERS" else "ALPHABET",
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Black
                    )
                }
                ArtButton(
                    text = when {
                        useAdvancedNumberSection ->
                            "▶ 20+"

                        useBasicNumberSection ->
                            "▶ 1-20"

                        else ->
                            "▶ ABC"
                    },
                    onClick = { playBottomSection() },
                    modifier = Modifier.width(95.dp),
                    heightDp = 46,
                    fontSize = 14
                )
            }
            if (useAdvancedNumberSection) {

                AdvancedNumberGrid(
                    items = bottomItems,
                    play = ::playBottomItem
                )

            } else {

                AlphabetGrid(
                    items = bottomItems,
                    play = ::playBottomItem,
                    columns =
                        if (useBasicNumberSection)
                            4
                        else
                            7
                )
            }

            Spacer(Modifier.height(14.dp))
            ArtButton(
                text = "Back",
                onClick = back,
                modifier = Modifier.fillMaxWidth(0.45f),
                backgroundResId = R.drawable.redbutton
            )
            Spacer(Modifier.height(18.dp))
        }
    }

    if (showGrammarInfo) {
        GrammarInfoDialog(
            text = bookData.grammarInfoText,
            close = { showGrammarInfo = false }
        )
    }
}

@Composable
private fun FramedSection(content: @Composable () -> Unit) {
    Box(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .background(darkPanelColor, RoundedCornerShape(14.dp))
            .border(4.dp, frameOuterColor, RoundedCornerShape(14.dp))
            .padding(4.dp)
            .border(2.dp, frameInnerColor, RoundedCornerShape(12.dp))
            .padding(7.dp)
    ) {
        Column { content() }
    }
}

@Composable
private fun GrammarInfoDialog(text: String, close: () -> Unit) {
    val configuration = LocalConfiguration.current
    val maxDialogHeight = (configuration.screenHeightDp * 0.86f).dp
    val textScrollState = rememberScrollState()
    val showScrollHint = text.length > 320

    Dialog(
        onDismissRequest = close,
        properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = maxDialogHeight)
                .background(Color(0xFFF4F4F4), RoundedCornerShape(18.dp))
                .border(4.dp, frameOuterColor, RoundedCornerShape(18.dp))
                .padding(4.dp)
                .border(2.dp, frameInnerColor, RoundedCornerShape(15.dp))
                .padding(14.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("GRAMMAR", color = frameOuterColor, fontSize = 21.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(8.dp))
                Box(modifier = Modifier.weight(1f, fill = false).fillMaxWidth()) {
                    Text(
                        text = text,
                        color = Color.Black,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 16.sp,
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(end = if (showScrollHint) 20.dp else 0.dp)
                            .verticalScroll(textScrollState)
                    )
                    if (showScrollHint) {
                        Text(
                            text = "▲\n│\n│\n▼",
                            color = frameOuterColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center,
                            lineHeight = 14.sp,
                            modifier = Modifier
                                .align(Alignment.CenterEnd)
                                .background(Color(0xCCF4F4F4), RoundedCornerShape(8.dp))
                                .padding(horizontal = 3.dp, vertical = 5.dp)
                        )
                    }
                }
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .background(frameOuterColor, RoundedCornerShape(12.dp))
                        .clickable { close() }
                        .padding(horizontal = 30.dp, vertical = 9.dp)
                ) {
                    Text("OK", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
private fun AudioTitle(item: BookAudioItem, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .background(darkPanelColor, RoundedCornerShape(12.dp))
            .border(4.dp, frameOuterColor, RoundedCornerShape(12.dp))
            .padding(3.dp)
            .border(2.dp, frameInnerColor, RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 5.dp)
    ) {
        Text(item.english, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black)
    }
}

@Composable
private fun SectionTitle(item: BookAudioItem, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Text(
        text = item.english,
        color = Color.White,
        fontSize = 19.sp,
        fontWeight = FontWeight.Black,
        textAlign = TextAlign.Center,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 4.dp)
            .clickable { onClick() }
            .padding(3.dp)
    )
}

@Composable
private fun WordGrid(items: Array<BookAudioItem>, columns: Int, play: (BookAudioItem) -> Unit) {
    var i = 0
    while (i < items.size) {
        Row(Modifier.fillMaxWidth()) {
            var col = 0
            while (col < columns) {
                val index = i + col
                if (index < items.size) WordCell(items[index], Modifier.weight(1f), play) else Spacer(Modifier.weight(1f))
                if (col < columns - 1) Spacer(Modifier.width(2.dp))
                col++
            }
        }
        Spacer(Modifier.height(2.dp))
        i += columns
    }
}

@Composable
private fun WordCell(item: BookAudioItem, modifier: Modifier, play: (BookAudioItem) -> Unit) {
    Column(
        modifier = modifier
            .clickable { play(item) }
            .padding(horizontal = 5.dp, vertical = 6.dp)
    ) {
        Text(text = item.english, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold, lineHeight = 18.sp)
        if (item.translation.isNotEmpty()) {
            Text(text = item.translation, color = Color(0xFFE0E0E0), fontSize = 11.sp, fontWeight = FontWeight.Normal, lineHeight = 13.sp)
        }
    }
}

@Composable
private fun AdvancedNumberGrid(
    items: Array<BookAudioItem>,
    play: (BookAudioItem) -> Unit
) {

    /*
     * 20-90:
     * short enough for the familiar 4-column layout.
     */
    val tens =
        items.take(8)

    var index = 0

    while (index < tens.size) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =
                Arrangement.spacedBy(4.dp)
        ) {

            repeat(4) { column ->

                val itemIndex =
                    index + column

                if (itemIndex < tens.size) {

                    AdvancedNumberCell(
                        item = tens[itemIndex],
                        modifier =
                            Modifier.weight(1f),
                        play = play,
                        mode = 0
                    )

                } else {

                    Spacer(
                        Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(
            Modifier.height(5.dp)
        )

        index += 4
    }


    /*
     * 100 / 120 / 1100 / 4500:
     * two columns give both the digits and written form room.
     */
    val hundreds =
        items
            .drop(8)
            .take(4)

    index = 0

    while (index < hundreds.size) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement =
                Arrangement.spacedBy(6.dp)
        ) {

            repeat(2) { column ->

                val itemIndex =
                    index + column

                if (
                    itemIndex <
                    hundreds.size
                ) {

                    AdvancedNumberCell(
                        item =
                            hundreds[itemIndex],
                        modifier =
                            Modifier.weight(1f),
                        play = play,
                        mode = 1
                    )

                } else {

                    Spacer(
                        Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(
            Modifier.height(6.dp)
        )

        index += 2
    }


    /*
     * Thousands through trillion:
     * one full-width row each.
     *
     * This prevents numbers such as
     * 1,000,000,000,000 from wrapping vertically.
     */
    items
        .drop(12)
        .forEach { item ->

            AdvancedNumberCell(
                item = item,
                modifier =
                    Modifier.fillMaxWidth(),
                play = play,
                mode = 2
            )

            Spacer(
                Modifier.height(6.dp)
            )
        }
}


@Composable
private fun AdvancedNumberCell(
    item: BookAudioItem,
    modifier: Modifier,
    play: (BookAudioItem) -> Unit,
    mode: Int
) {

    val numberFontSize =
        when {

            mode == 0 ->
                20.sp

            item.english.length >= 15 ->
                15.sp

            item.english.length >= 11 ->
                17.sp

            else ->
                20.sp
        }


    val translationFontSize =
        when (mode) {

            0 ->
                8.sp

            1 ->
                10.sp

            else ->
                11.sp
        }


    Column(
        modifier =
            modifier
                .background(
                    darkPanelColor,
                    RoundedCornerShape(8.dp)
                )
                .border(
                    3.dp,
                    frameOuterColor,
                    RoundedCornerShape(8.dp)
                )
                .padding(2.dp)
                .border(
                    1.dp,
                    frameInnerColor,
                    RoundedCornerShape(6.dp)
                )
                .clickable {
                    play(item)
                }
                .padding(
                    horizontal =
                        if (mode == 2)
                            10.dp
                        else
                            4.dp,
                    vertical = 7.dp
                ),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = item.english,
            color = Color.White,
            fontSize = numberFontSize,
            fontWeight = FontWeight.Black,
            maxLines = 1,
            softWrap = false,
            textAlign = TextAlign.Center,
            modifier =
                Modifier.fillMaxWidth()
        )


        Spacer(
            Modifier.height(2.dp)
        )


        Text(
            text = item.translation,
            color = Color(0xFFE0E0E0),
            fontSize =
                translationFontSize,
            maxLines =
                if (mode == 1)
                    2
                else
                    1,
            softWrap =
                mode == 1,
            textAlign = TextAlign.Center,
            modifier =
                Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun AlphabetGrid(
    items: Array<BookAudioItem>,
    play: (BookAudioItem) -> Unit,
    columns: Int = 7
) {
    var i = 0
    while (i < items.size) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            var col = 0
            while (col < columns) {
                val index = i + col
                if (index < items.size) AlphabetCell(items[index], play) else Spacer(Modifier.width(42.dp))
                col++
            }
        }
        Spacer(Modifier.height(5.dp))
        i += columns
    }
}

@Composable
private fun AlphabetCell(item: BookAudioItem, play: (BookAudioItem) -> Unit) {
    val isNumber = item.english.toIntOrNull() != null
    val translationFontSize = when {
        isNumber -> 7.sp
        item.english == "W" -> 7.sp
        else -> 9.sp
    }
    val cellWidth = if (isNumber) 54.dp else 42.dp
    Column(
        modifier = Modifier
            .width(cellWidth)
            .background(darkPanelColor, RoundedCornerShape(8.dp))
            .border(3.dp, frameOuterColor, RoundedCornerShape(8.dp))
            .padding(2.dp)
            .border(1.dp, frameInnerColor, RoundedCornerShape(6.dp))
            .padding(3.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = item.english, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black, modifier = Modifier.clickable { play(item) })
        Text(text = item.translation, color = Color(0xFFE0E0E0), fontSize = translationFontSize, maxLines = 1, softWrap = false, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
    }
}
