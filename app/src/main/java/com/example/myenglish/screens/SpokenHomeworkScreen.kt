package com.example.myenglish.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.ContextCompat
import com.example.myenglish.R
import com.example.myenglish.components.ArtButton
import com.example.myenglish.components.Header
import com.example.myenglish.data.SpokenHomeworkSentence
import com.example.myenglish.sendHomeworkReportToTeacher
import com.example.myenglish.utils.cleanAnswer
import com.example.myenglish.utils.currentDateTimeText
import com.example.myenglish.utils.rememberInAppSpeechRecognizer
import com.example.myenglish.utils.isCorrectAnswer
import java.util.Locale

private val errorRed = Color(0xFFC62828)
private val successGreen = Color(0xFF2E7D32)

private val spokenCorrectMessages = arrayOf(
    "Nailed it. The microphone is clapping.",
    "English escaped your mouth perfectly.",
    "The robot ear approves.",
    "Boom. Spoken like a tiny legend.",
    "That sentence just got a trophy.",
    "Your voice did homework. Respect.",
    "Speech wizard activated.",
    "The grammar goblin is impressed."
)

private val spokenWrongMessages = arrayOf(
    "Almost! One word is doing parkour.",
    "The robot ear heard drama. Try again.",
    "Close, but English wants a rematch.",
    "That sentence needs a tiny rescue mission.",
    "A word escaped. Catch it with your voice.",
    "Not yet, brave microphone warrior.",
    "English said: nice try, now again.",
    "The red words are being dramatic."
)

private val spokenHintButtons = arrayOf(
    "Choose a spoiler word",
    "Open clue slots",
    "Summon word blanks",
    "Deploy hint underlines",
    "Call the clue goblin",
    "Unlock tiny mercy"
)

@Composable
fun SpokenHomework(
    name: String,
    studentName: String,
    sentences: Array<SpokenHomeworkSentence>,
    done: () -> Unit,
    back: () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("my_english_prefs", android.content.Context.MODE_PRIVATE) }
    val scroll = rememberScrollState()
    val progressKey = remember(name) { "spoken_progress_" + name.lowercase().replace(" ", "_") }

    val answers = remember(sentences.size) { mutableStateListOf<String>().apply { repeat(sentences.size) { add("") } } }
    val firstAnswers = remember(sentences.size) { mutableStateListOf<String>().apply { repeat(sentences.size) { add("") } } }
    val attempts = remember(sentences.size) { mutableStateListOf<Int>().apply { repeat(sentences.size) { add(0) } } }
    val hintStates = remember(sentences.size) { mutableStateListOf<String>().apply { repeat(sentences.size) { add("") } } }

    var activeIndex by remember { mutableIntStateOf(-1) }
    var listeningIndex by remember { mutableIntStateOf(-1) }
    var msg by remember { mutableStateOf("") }
    var msgIsError by remember { mutableStateOf(false) }
    var sending by remember { mutableStateOf(false) }
    var submitted by remember { mutableStateOf(false) }
    var showInstructions by remember { mutableStateOf(false) }
    var scrollTopRequest by remember { mutableIntStateOf(0) }
    var ttsReady by remember { mutableStateOf(false) }

    fun saveProgress() {
        if (submitted) return

        val editor = prefs.edit()
        editor.putInt("${progressKey}_count", sentences.size)
        editor.putString("${progressKey}_msg", msg)
        editor.putBoolean("${progressKey}_msg_error", msgIsError)
        var i = 0
        while (i < sentences.size) {
            editor.putString("${progressKey}_answer_$i", answers[i])
            editor.putString("${progressKey}_first_answer_$i", firstAnswers[i])
            editor.putInt("${progressKey}_attempts_$i", attempts[i])
            editor.putString("${progressKey}_hints_$i", hintStates[i])
            i++
        }
        editor.apply()
    }

    fun clearProgress() {
        val editor = prefs.edit()
        val count = prefs.getInt("${progressKey}_count", sentences.size)
        editor.remove("${progressKey}_count")
        editor.remove("${progressKey}_msg")
        editor.remove("${progressKey}_msg_error")
        var i = 0
        while (i < count) {
            editor.remove("${progressKey}_answer_$i")
            editor.remove("${progressKey}_first_answer_$i")
            editor.remove("${progressKey}_attempts_$i")
            editor.remove("${progressKey}_hints_$i")
            i++
        }
        editor.apply()
    }

    fun setTopMessage(text: String, isError: Boolean) {
        msg = text
        msgIsError = isError
    }

    fun allCorrect(): Boolean {
        if (sentences.isEmpty()) return false
        var i = 0
        while (i < sentences.size) {
            if (!isCorrectAnswer(answers[i], sentences[i].english)) return false
            i++
        }
        return true
    }

    LaunchedEffect(progressKey, sentences.size) {
        if (prefs.getInt("${progressKey}_count", -1) == sentences.size) {
            var i = 0
            while (i < sentences.size) {
                answers[i] = prefs.getString("${progressKey}_answer_$i", "") ?: ""
                firstAnswers[i] = prefs.getString("${progressKey}_first_answer_$i", "") ?: ""
                attempts[i] = prefs.getInt("${progressKey}_attempts_$i", 0)
                hintStates[i] = prefs.getString("${progressKey}_hints_$i", "") ?: ""
                i++
            }
            msg = prefs.getString("${progressKey}_msg", "") ?: ""
            msgIsError = prefs.getBoolean("${progressKey}_msg_error", false)
        }
    }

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

    LaunchedEffect(scrollTopRequest) {
        if (scrollTopRequest > 0) scroll.animateScrollTo(0)
    }

    DisposableEffect(Unit) {
        onDispose {
            saveProgress()
            textToSpeech.stop()
            textToSpeech.shutdown()
        }
    }

    fun speakHintWord(word: String) {
        if (ttsReady && word.isNotBlank()) {
            textToSpeech.speak(word, TextToSpeech.QUEUE_FLUSH, null, "hint_word_$word")
        } else {
            setTopMessage("This phone is not ready to pronounce English yet. The tiny speaker needs English magic installed.", true)
            saveProgress()
            scrollTopRequest++
        }
    }

    val instructionsSeenKey = "spoken_homework_instructions_seen"

    LaunchedEffect(Unit) {
        if (!prefs.getBoolean(instructionsSeenKey, false)) showInstructions = true
    }

    val speechRecognizer = rememberInAppSpeechRecognizer(
        onResult = { spokenText ->
            val index = activeIndex
            activeIndex = -1

            if (index in sentences.indices) {
                if (spokenText.isNotBlank()) {
                    attempts[index] = attempts[index] + 1
                    val formattedAnswer = applyExpectedPunctuation(spokenText, sentences[index].english)
                    answers[index] = formattedAnswer

                    if (firstAnswers[index].isBlank()) {
                        firstAnswers[index] = formattedAnswer
                    }

                    if (isCorrectAnswer(answers[index], sentences[index].english)) {
                        setTopMessage(spokenCorrectMessages[index % spokenCorrectMessages.size], false)
                    } else {
                        setTopMessage(spokenWrongMessages[index % spokenWrongMessages.size], true)
                    }
                    saveProgress()
                } else {
                    setTopMessage("The microphone heard mysterious silence. Try again.", true)
                    saveProgress()
                }
            }
        },
        onError = { error ->
            val index = activeIndex
            activeIndex = -1
            if (index in sentences.indices) {
                setTopMessage(error, true)
                saveProgress()
            }
        },
        onListeningChanged = { listening ->
            listeningIndex = if (listening) activeIndex else -1
        }
    )

    fun launchSpeech(index: Int) {
        if (listeningIndex != -1) return
        activeIndex = index
        speechRecognizer.start()
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val index = activeIndex
        if (granted && index in sentences.indices) {
            launchSpeech(index)
        } else {
            activeIndex = -1
            setTopMessage("Microphone permission is needed. The robot ear cannot work without ears.", true)
            saveProgress()
        }
    }

    fun startSpeaking(index: Int) {
        activeIndex = index
        val hasPermission = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED

        if (hasPermission) launchSpeech(index) else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    fun buildReport(): String {
        val builder = StringBuilder()
        builder.append("Student: ").append(studentName).append("\n")
        builder.append("Submitted at: ").append(currentDateTimeText()).append("\n")
        builder.append("Lesson: ").append(name).append("\n")
        builder.append("Homework: Spoken homework\n\n")

        var i = 0
        while (i < sentences.size) {
            val firstTry = if (firstAnswers[i].isNotBlank()) firstAnswers[i] else answers[i]

            builder.append(i + 1).append(". Expected English: ").append(sentences[i].english).append("\n")
            builder.append("First recognized speech: ").append(firstTry).append("\n")
            builder.append("Attempts: ").append(attempts[i]).append("\n")
            builder.append("Hints used: ").append(selectedHintIndexes(hintStates[i]).size).append("\n\n")
            i++
        }

        return builder.toString()
    }

    fun submit() {
        if (submitted) return

        if (!allCorrect()) {
            setTopMessage("The red words are still partying. Fix every sentence first.", true)
            saveProgress()
            scrollTopRequest++
            return
        }

        sending = true
        setTopMessage("Sending your spoken masterpiece...", false)
        saveProgress()
        scrollTopRequest++
        val finalReport = buildReport()

        sendHomeworkReportToTeacher(
            studentName = studentName,
            lessonName = name,
            homeworkType = "Spoken homework",
            scoreText = "${sentences.size} / ${sentences.size}",
            report = finalReport
        ) { success ->
            Handler(Looper.getMainLooper()).post {
                sending = false
                if (success) {
                    submitted = true
                    setTopMessage("Boom! Your spoken masterpiece reached your teacher.", false)
                    clearProgress()
                    done()
                    scrollTopRequest++
                } else {
                    setTopMessage("Failed to send report. Please try again when the internet goblin behaves.", true)
                    saveProgress()
                    scrollTopRequest++
                }
            }
        }
    }

    if (showInstructions) {
        SpokenInstructionsDialog(
            close = {
                prefs.edit().putBoolean(instructionsSeenKey, true).apply()
                showInstructions = false
            }
        )
    }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(scroll)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Header(name, "Spoken")

        Spacer(Modifier.height(8.dp))

        ArtButton(
            text = "Instructions",
            onClick = { showInstructions = true },
            modifier = Modifier.fillMaxWidth(0.55f),
            backgroundResId = R.drawable.graybutton,
            heightDp = 48,
            fontSize = 15
        )

        if (msg.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = msg,
                color = if (msgIsError) errorRed else successGreen,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                style = LocalTextStyle.current.copy(shadow = Shadow(Color.White, Offset(1f, 1f), 3f))
            )
        }

        Spacer(Modifier.height(16.dp))

        var i = 0
        while (i < sentences.size) {
            val index = i
            SpokenSentenceCard(
                number = index + 1,
                sentence = sentences[index],
                answer = answers[index],
                attempts = attempts[index],
                hintState = hintStates[index],
                submitted = submitted,
                isListening = listeningIndex == index,
                speechBusy = listeningIndex != -1,
                speak = {
                    if (listeningIndex == index) {
                        speechRecognizer.finish()
                    } else {
                        startSpeaking(index)
                    }
                },
                openHints = {
                    if (!submitted && attempts[index] >= 5 && hintStates[index].isBlank()) {
                        hintStates[index] = "open:"
                        saveProgress()
                    }
                },
                chooseHintWord = { wordIndex ->
                    if (!submitted) {
                        hintStates[index] = addHintIndex(hintStates[index], wordIndex)
                        saveProgress()
                    }
                },
                hearHintWord = { word -> speakHintWord(word) },
                messageIndex = index
            )
            Spacer(Modifier.height(12.dp))
            i++
        }

        if (submitted) {
            Button(
                onClick = { },
                enabled = false,
                modifier = Modifier.fillMaxWidth(0.85f),
                colors = ButtonDefaults.buttonColors(
                    disabledContainerColor = successGreen,
                    disabledContentColor = Color.White
                )
            ) {
                Text("Voice mission complete")
            }
        } else {
            ArtButton(
                text = if (sending) "Sending..." else "Voice mission complete",
                onClick = { if (!sending) submit() },
                enabled = !sending,
                modifier = Modifier.fillMaxWidth(0.85f),
                backgroundResId = R.drawable.graybutton,
                fontSize = 16
            )
        }

        Spacer(Modifier.height(16.dp))

        ArtButton(
            text = "Back",
            onClick = {
                if (submitted) clearProgress() else saveProgress()
                back()
            },
            modifier = Modifier.fillMaxWidth(0.45f),
            backgroundResId = R.drawable.redbutton
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SpokenSentenceCard(
    number: Int,
    sentence: SpokenHomeworkSentence,
    answer: String,
    attempts: Int,
    hintState: String,
    submitted: Boolean,
    isListening: Boolean,
    speechBusy: Boolean,
    speak: () -> Unit,
    openHints: () -> Unit,
    chooseHintWord: (Int) -> Unit,
    hearHintWord: (String) -> Unit,
    messageIndex: Int
) {
    val currentOk = isCorrectAnswer(answer, sentence.english)
    val selectedHints = selectedHintIndexes(hintState)
    val hintTokens = expectedDisplayTokens(sentence.english)
    val wordsCorrectButWrongOrder = answer.isNotBlank() && !currentOk && sameCleanWordsDifferentOrder(answer, sentence.english)

    Card(Modifier.fillMaxWidth(), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
        Column(Modifier.fillMaxWidth().padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "$number. ${sentence.portuguese}",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )

                if (answer.isNotBlank()) {
                    Text(
                        text = if (currentOk) "✓" else "✕",
                        color = if (currentOk) successGreen else errorRed,
                        fontSize = 54.sp
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            ArtButton(
                text = if (isListening) "✓ I'm finished" else "🎙 Speak",
                onClick = speak,
                modifier = Modifier.fillMaxWidth(0.55f),
                backgroundResId = if (isListening) R.drawable.redbutton else R.drawable.bluebutton,
                heightDp = 54,
                fontSize = 17,
                enabled = !submitted && (!speechBusy || isListening)
            )

            Spacer(Modifier.height(8.dp))

            Text("Android heard:", fontWeight = FontWeight.Bold, color = Color(0xFF555555))
            Spacer(Modifier.height(4.dp))

            Box(
                modifier = Modifier.fillMaxWidth().background(Color(0xFFF4F4F4), MaterialTheme.shapes.small).padding(10.dp)
            ) {
                if (answer.isNotBlank()) {
                    Text(
                        text =
                            if (
                                isCorrectAnswer(
                                    answer,
                                    sentence.english
                                )
                            ) {
                                buildAnnotatedString {
                                    val start = length

                                    append(answer)

                                    addStyle(
                                        SpanStyle(
                                            color = successGreen
                                        ),
                                        start,
                                        length
                                    )
                                }
                            } else {
                                coloredAnswer(
                                    answer,
                                    sentence.english
                                )
                            },
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            Text("Tries: $attempts / 5")

            if (answer.isNotBlank()) {
                Text(
                    text = if (currentOk) {
                        spokenCorrectMessages[messageIndex % spokenCorrectMessages.size]
                    } else if (wordsCorrectButWrongOrder) {
                        "The order is incorrect."
                    } else {
                        spokenWrongMessages[messageIndex % spokenWrongMessages.size]
                    },
                    color = if (currentOk) successGreen else errorRed,
                    fontWeight = FontWeight.Bold
                )
            }

            if (!currentOk && attempts >= 5 && !submitted && hintState.isBlank()) {
                Spacer(Modifier.height(6.dp))
                ArtButton(
                    text = spokenHintButtons[messageIndex % spokenHintButtons.size],
                    onClick = openHints,
                    modifier = Modifier.fillMaxWidth(0.75f),
                    backgroundResId = R.drawable.graybutton,
                    heightDp = 52,
                    fontSize = 15
                )
            } else if (!currentOk && attempts in 1..4) {
                Text(
                    text = "Speak ${5 - attempts} more time(s) to unlock the clue goblin.",
                    color = errorRed,
                    fontWeight = FontWeight.Bold
                )
            }

            if (hintState.startsWith("open:")) {
                Spacer(Modifier.height(8.dp))
                Text("Choose a word to reveal. Tap revealed words to hear them.")
                Spacer(Modifier.height(5.dp))

                FlowRow(modifier = Modifier.fillMaxWidth()) {
                    var i = 0
                    while (i < hintTokens.size) {
                        val wordIndex = i
                        val token = hintTokens[wordIndex]
                        val revealed = selectedHints.contains(wordIndex)
                        Text(
                            text = if (revealed) token else underlineToken(token),
                            color = if (revealed) Color(0xFF0D3D7A) else Color(0xFF555555),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier
                                .padding(end = 8.dp, bottom = 4.dp)
                                .clickable {
                                    if (revealed) hearHintWord(cleanAnswer(token)) else chooseHintWord(wordIndex)
                                }
                        )
                        i++
                    }
                }

                Text("Spoilers used: ${selectedHints.size}")
            }
        }
    }
}

@Composable
private fun SpokenInstructionsDialog(close: () -> Unit) {
    val configuration = LocalConfiguration.current
    val maxDialogHeight = (configuration.screenHeightDp * 0.86f).dp
    val instructionScroll = rememberScrollState()

    Dialog(
        onDismissRequest = close,
        properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = maxDialogHeight)
                .background(Color(0xFFF4F4F4), MaterialTheme.shapes.large)
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Como funciona esta tarefa",
                color = Color(0xFF0D3D7A),
                fontSize = 21.sp,
                fontWeight = FontWeight.Black,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(10.dp))

            Box(modifier = Modifier.weight(1f, fill = false).fillMaxWidth()) {
                Text(
                    text = "1. Leia a frase em português.\n\n" +
                            "2. Toque no microfone e fale a resposta em inglês.\n\n" +
                            "3. O aplicativo vai escrever o que entendeu, mas você não poderá digitar a resposta.\n\n" +
                            "4. As palavras corretas ficam em preto. As palavras incorretas aparecem em vermelho.\n\n" +
                            "5. Se faltar uma palavra, o aplicativo mostra um espaço sublinhado em vermelho no lugar dela.\n\n" +
                            "6. Pontuação e letras maiúsculas são ajustadas automaticamente pelo aplicativo.\n\n" +
                            "7. Depois de 5 tentativas, o botão de dica aparece. Você escolhe qual palavra quer revelar. Depois, pode tocar na palavra revelada para ouvir a pronúncia.\n\n" +
                            "Importante: faça a atividade em um lugar silencioso, sem TV, música, conversa ou barulho de fundo. Esta tarefa usa reconhecimento de voz em inglês. Fale em inglês, de preferência perto do microfone, e faça a atividade com internet.",
                    color = Color.Black,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 17.sp,
                    modifier = Modifier.fillMaxWidth().padding(end = 20.dp).verticalScroll(instructionScroll)
                )

                Text(
                    text = "▲\n│\n│\n▼",
                    color = Color(0xFF0D3D7A),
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

            Spacer(Modifier.height(14.dp))

            ArtButton(
                text = "Entendi! Bora falar inglês 🎙",
                onClick = close,
                modifier = Modifier.fillMaxWidth(),
                heightDp = 54,
                fontSize = 15
            )
        }
    }
}

private fun applyExpectedPunctuation(raw: String, expected: String): String {
    val cleaned = raw.trim().removeSuffix(".").removeSuffix("?").removeSuffix("!").trim()
    if (cleaned.isBlank()) return ""

    val firstUpper = cleaned.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    val punctuation = when {
        expected.trim().endsWith("?") -> "?"
        expected.trim().endsWith("!") -> "!"
        else -> "."
    }

    return firstUpper + punctuation
}

private fun coloredAnswer(answer: String, expected: String) = buildAnnotatedString {
    val expectedWords = cleanAnswer(expected).split(" ").filter { it.isNotBlank() }
    val studentRanges = wordRanges(answer)
    val studentWords = studentRanges.map { cleanAnswer(answer.substring(it.first, it.last)) }
    val matchMap = matchingStudentToExpected(studentWords, expectedWords)

    var expectedCursor = 0
    var i = 0

    while (i < studentRanges.size) {
        val range = studentRanges[i]
        val studentWord = studentWords[i]
        val expectedIndex = matchMap[i]

        if (expectedIndex != null && expectedIndex >= expectedCursor) {
            while (expectedCursor < expectedIndex && noWrongWordCanFillExpectedSlot(i, expectedIndex, matchMap)) {
                appendMissingUnderline()
                expectedCursor++
            }
        }

        val start = length
        append(answer.substring(range.first, range.last))
        val end = length

        if (studentWord.isNotBlank() && expectedIndex == null) {
            addStyle(SpanStyle(color = errorRed), start, end)
            if (expectedCursor < expectedWords.size) expectedCursor++
        }

        append(" ")
        if (expectedIndex != null && expectedIndex >= expectedCursor) expectedCursor = expectedIndex + 1
        i++
    }

    while (expectedCursor < expectedWords.size) {
        appendMissingUnderline()
        expectedCursor++
    }
}

private fun noWrongWordCanFillExpectedSlot(
    currentStudentIndex: Int,
    matchedExpectedIndex: Int,
    matchMap: Map<Int, Int>
): Boolean {
    var i = currentStudentIndex - 1
    while (i >= 0) {
        if (!matchMap.containsKey(i)) return false
        val previousExpectedIndex = matchMap[i] ?: -1
        if (previousExpectedIndex < matchedExpectedIndex) return true
        i--
    }
    return true
}

private fun androidx.compose.ui.text.AnnotatedString.Builder.appendMissingUnderline() {
    val start = length
    append("____ ")
    val end = length
    addStyle(SpanStyle(color = errorRed, textDecoration = TextDecoration.Underline), start, end)
}

private fun matchingStudentToExpected(studentWords: List<String>, expectedWords: List<String>): Map<Int, Int> {
    val result = mutableMapOf<Int, Int>()
    val usedExpectedIndexes = mutableSetOf<Int>()

    var i = 0
    while (i < studentWords.size) {
        var found = -1
        var j = 0
        while (j < expectedWords.size && found == -1) {
            if (!usedExpectedIndexes.contains(j) && studentWords[i] == expectedWords[j]) found = j
            j++
        }
        if (found != -1) {
            result[i] = found
            usedExpectedIndexes.add(found)
        }
        i++
    }

    return result
}

private fun sameCleanWordsDifferentOrder(answer: String, expected: String): Boolean {
    val answerWords = cleanAnswer(answer).split(" ").filter { it.isNotBlank() }
    val expectedWords = cleanAnswer(expected).split(" ").filter { it.isNotBlank() }

    if (answerWords.size != expectedWords.size) return false
    if (answerWords == expectedWords) return false
    return answerWords.sorted() == expectedWords.sorted()
}

private fun selectedHintIndexes(state: String): Set<Int> {
    if (!state.startsWith("open:")) return emptySet()
    val raw = state.removePrefix("open:")
    if (raw.isBlank()) return emptySet()

    return raw.split(",").mapNotNull { it.toIntOrNull() }.toSet()
}

private fun addHintIndex(state: String, index: Int): String {
    val selected = selectedHintIndexes(state).toMutableSet()
    selected.add(index)
    return "open:" + selected.sorted().joinToString(",")
}

private fun expectedDisplayTokens(text: String): List<String> {
    return text.trim().split(" ").filter { it.isNotBlank() }
}

private fun underlineToken(token: String): String {
    val punctuation = token.takeLastWhile { !it.isLetterOrDigit() }
    return "____$punctuation"
}

private fun wordRanges(text: String): List<IntRange> {
    val ranges = mutableListOf<IntRange>()
    var start = -1
    var i = 0

    while (i < text.length) {
        val isWordChar = text[i].isLetterOrDigit() || text[i] == '’' || text[i] == '\''
        if (isWordChar && start == -1) start = i
        if (!isWordChar && start != -1) {
            ranges.add(IntRange(start, i))
            start = -1
        }
        i++
    }

    if (start != -1) ranges.add(IntRange(start, text.length))
    return ranges
}
