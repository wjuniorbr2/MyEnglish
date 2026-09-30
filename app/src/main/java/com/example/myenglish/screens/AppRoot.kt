package com.example.myenglish.screens
import com.example.myenglish.retryPendingPracticeReports

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myenglish.R
import com.example.myenglish.components.ArtButton
import com.example.myenglish.components.BugReportOverlay
import com.example.myenglish.components.StudentNameDialog
import com.example.myenglish.data.HomeworkData
import com.example.myenglish.data.PracticeData
import com.example.myenglish.utils.clearAttempt
import com.example.myenglish.utils.displayStudentName
import com.example.myenglish.utils.resetAttemptLists
import com.example.myenglish.utils.restoreAttempt
import com.example.myenglish.utils.saveAttempt

@Composable
fun AppRoot() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("my_english_prefs", android.content.Context.MODE_PRIVATE) }

    var screen by remember { mutableStateOf("home") }
    var selectedLesson by remember { mutableStateOf("Lesson 1") }
    var activeHomeworkLesson by remember { mutableStateOf("Lesson 1") }
    var returnToHomeworkScreen by remember { mutableStateOf<String?>(null) }
    var returnToPracticeScreen by remember { mutableStateOf<String?>(null) }
    var showChoices by remember { mutableStateOf(false) }
    var studentName by remember { mutableStateOf(prefs.getString("student_name", "") ?: "") }
    var showNameDialog by remember { mutableStateOf(studentName == "") }
    var doneVersion by remember { mutableIntStateOf(0) }

    val answers = remember { mutableStateListOf<String>() }
    val plays = remember { mutableStateListOf<Int>() }
    val hints = remember { mutableStateListOf<Int>() }
    val firstCorrect = remember { mutableStateListOf<Boolean>() }

    var submitStep by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }
    var report by remember { mutableStateOf("") }

    fun resetAttempt(sentenceCount: Int) {
        resetAttemptLists(sentenceCount, answers, plays, hints, firstCorrect)
    }

    fun listeningAttemptName(
        lessonName: String,
        listeningNumber: Int = 1
    ): String {

        return if (lessonName == "Lesson 9") {
            "$lessonName Listening $listeningNumber"
        } else {
            lessonName
        }
    }

    fun currentListeningNumber(): Int {

        return when (screen) {
            "homework9_2" -> 2
            else -> 1
        }
    }

    fun saveCurrentAttempt() {

        saveAttempt(
            prefs,
            listeningAttemptName(
                activeHomeworkLesson,
                currentListeningNumber()
            ),
            submitStep,
            score,
            message,
            answers,
            plays,
            hints,
            firstCorrect
        )
    }

    fun clearCurrentAttempt(
        lessonName: String,
        listeningNumber: Int = 1
    ) {

        clearAttempt(
            prefs,
            listeningAttemptName(
                lessonName,
                listeningNumber
            )
        )
    }

    fun restoreCurrentAttempt(
        lessonName: String,
        listeningNumber: Int,
        sentenceCount: Int
    ): Boolean {

        val restoredAttempt =
            restoreAttempt(
                prefs,
                listeningAttemptName(
                    lessonName,
                    listeningNumber
                ),
                sentenceCount,
                answers,
                plays,
                hints,
                firstCorrect
            )
                ?: return false

        submitStep =
            restoredAttempt.submitStep

        score =
            restoredAttempt.score

        message =
            restoredAttempt.message

        return true
    }

    LaunchedEffect(Unit) {
        resetAttempt(HomeworkData.sentencesForLesson("Lesson 1").size)
    }

    // Retry Practice reports saved while offline.
    LaunchedEffect(screen) {

        if (
            screen == "home" ||
            screen == "lesson" ||
            screen == "practiceMenu"
        ) {

            retryPendingPracticeReports(
                context.applicationContext
            )
        }
    }

    fun listeningDoneKey(
        lessonName: String,
        listeningNumber: Int = 1
    ): String {

        return listeningAttemptName(
            lessonName,
            listeningNumber
        )
            .lowercase()
            .replace(" ", "_") +
                "_listening_done"
    }

    fun writtenDoneKey(lessonName: String) = lessonName.lowercase().replace(" ", "_") + "_written_done"
    fun spokenDoneKey(lessonName: String) = lessonName.lowercase().replace(" ", "_") + "_spoken_done"

    fun listeningDoneForLesson(
        lessonName: String,
        listeningNumber: Int = 1
    ): Boolean {

        doneVersion

        return prefs.getBoolean(
            listeningDoneKey(
                lessonName,
                listeningNumber
            ),
            false
        )
    }

    fun writtenDoneForLesson(lessonName: String): Boolean {
        doneVersion
        return prefs.getBoolean(writtenDoneKey(lessonName), false)
    }

    fun spokenDoneForLesson(lessonName: String): Boolean {
        doneVersion
        return prefs.getBoolean(spokenDoneKey(lessonName), false)
    }

    fun markListeningDone(
        lessonName: String,
        listeningNumber: Int = 1
    ) {

        prefs.edit()
            .putBoolean(
                listeningDoneKey(
                    lessonName,
                    listeningNumber
                ),
                true
            )
            .apply()

        doneVersion++

        clearCurrentAttempt(
            lessonName,
            listeningNumber
        )
    }

    fun markWrittenDone(lessonName: String) {
        prefs.edit().putBoolean(writtenDoneKey(lessonName), true).apply()
        doneVersion++
    }

    fun markSpokenDone(lessonName: String) {
        prefs.edit().putBoolean(spokenDoneKey(lessonName), true).apply()
        doneVersion++
    }

    fun openListeningHomeworkNumber(
        listeningNumber: Int
    ) {

        val sentences =
            HomeworkData.sentencesForLesson(
                selectedLesson,
                listeningNumber
            )

        activeHomeworkLesson =
            selectedLesson

        val restored =
            restoreCurrentAttempt(
                selectedLesson,
                listeningNumber,
                sentences.size
            )

        if (
            !restored ||
            submitStep == 2 ||
            answers.size != sentences.size
        ) {
            resetAttempt(sentences.size)
            submitStep = 0
            score = 0
            message = ""
            report = ""
        }

        returnToHomeworkScreen = null
        returnToPracticeScreen = null

        screen =
            if (selectedLesson == "Lesson 9") {
                "homework9_$listeningNumber"
            } else {
                "homework"
            }
    }

    fun openListeningHomework() {

        activeHomeworkLesson =
            selectedLesson

        if (
            HomeworkData
                .hasSecondListeningHomework(
                    selectedLesson
                )
        ) {
            returnToHomeworkScreen = null
            returnToPracticeScreen = null
            screen = "listeningHomeworkChoice"
        } else {
            openListeningHomeworkNumber(1)
        }
    }

    fun openWrittenHomework() {
        activeHomeworkLesson = selectedLesson
        returnToHomeworkScreen = null
        returnToPracticeScreen = null
        screen = "writtenHomework"
    }

    fun openSpokenHomework() {
        activeHomeworkLesson = selectedLesson
        returnToHomeworkScreen = null
        returnToPracticeScreen = null
        screen = "spokenHomework"
    }

    fun openPractice() {
        activeHomeworkLesson = selectedLesson
        returnToHomeworkScreen = null
        returnToPracticeScreen = null
        screen = "practiceMenu"
    }

    fun openWrittenPractice() {
        activeHomeworkLesson = selectedLesson
        screen = "writtenPractice"
    }

    fun openListeningPractice() {
        activeHomeworkLesson = selectedLesson
        screen = "listeningPractice"
    }

    fun openSpokenPractice() {
        activeHomeworkLesson = selectedLesson
        screen = "practice"
    }

    fun openBookFromHomework(currentHomeworkScreen: String) {
        selectedLesson = activeHomeworkLesson
        returnToHomeworkScreen = currentHomeworkScreen
        returnToPracticeScreen = null
        screen = "book"
    }

    fun openBookFromPractice(currentPracticeScreen: String) {
        selectedLesson = activeHomeworkLesson
        returnToPracticeScreen = currentPracticeScreen
        returnToHomeworkScreen = null
        screen = "book"
    }

    fun goBackToHomework() {
        val homeworkScreen = returnToHomeworkScreen
        returnToHomeworkScreen = null
        if (homeworkScreen != null) screen = homeworkScreen
    }

    fun goBackToPractice() {
        val practiceScreen = returnToPracticeScreen
        returnToPracticeScreen = null
        if (practiceScreen != null) screen = practiceScreen
    }

    fun openBookFromLesson() {
        returnToHomeworkScreen = null
        returnToPracticeScreen = null
        screen = "book"
    }

    fun leaveBookToLesson() {
        returnToHomeworkScreen = null
        returnToPracticeScreen = null
        screen = "lesson"
    }

    BackHandler(enabled = screen != "home") {

        if (
            screen == "homework9_1" ||
            screen == "homework9_2"
        ) {
            screen =
                "listeningHomeworkChoice"

            return@BackHandler
        }


        if (
            screen ==
            "listeningHomeworkChoice"
        ) {
            screen = "lesson"

            return@BackHandler
        }

        if (screen == "homework") {
            screen = "lesson"
        } else if (screen == "writtenHomework") {
            screen = "lesson"
        } else if (screen == "spokenHomework") {
            screen = "lesson"
        } else if (screen == "practiceMenu") {
            screen = "lesson"
        } else if (screen == "writtenPractice") {
            screen = "practiceMenu"
        } else if (screen == "listeningPractice") {
            screen = "practiceMenu"
        } else if (screen == "practice") {
            screen = "practiceMenu"
        } else if (screen == "book") {
            if (returnToHomeworkScreen != null) {
                goBackToHomework()
            } else if (returnToPracticeScreen != null) {
                goBackToPractice()
            } else {
                leaveBookToLesson()
            }
        } else if (screen == "lesson") {
            screen = "home"
        }
    }

    val contentScreen = when {
        screen == "book" && returnToHomeworkScreen != null ->
            returnToHomeworkScreen!!

        screen == "book" && returnToPracticeScreen != null ->
            returnToPracticeScreen!!

        else -> screen
    }

    Box(modifier = Modifier.fillMaxSize()) {
        if (showNameDialog) {
            StudentNameDialog(studentName) { newName ->
                studentName = newName
                prefs.edit().putString("student_name", newName).apply()
                showNameDialog = false
            }
        }

        when (contentScreen) {
            "home" -> Home(
                studentName = displayStudentName(studentName),
                onChangeName = { showNameDialog = true },
                openLesson = { lesson ->
                    selectedLesson = lesson
                    showChoices = false
                    returnToHomeworkScreen = null
                    returnToPracticeScreen = null
                    screen = "lesson"
                }
            )

            "lesson" -> Lesson(
                name = selectedLesson,
                listeningDone =
                    if (selectedLesson == "Lesson 9") {
                        listeningDoneForLesson(
                            selectedLesson,
                            1
                        ) &&
                            listeningDoneForLesson(
                                selectedLesson,
                                2
                            )
                    } else {
                        listeningDoneForLesson(
                            selectedLesson
                        )
                    },
                writtenDone = writtenDoneForLesson(selectedLesson),
                spokenDone = spokenDoneForLesson(selectedLesson),
                showChoices = showChoices,
                showHomework = { showChoices = true },
                openBook = { openBookFromLesson() },
                openPractice = { openPractice() },
                openListening = { openListeningHomework() },
                openWritten = { openWrittenHomework() },
                openSpoken = { openSpokenHomework() },
                back = { screen = "home" }
            )

            "book" -> Unit

            "listeningHomeworkChoice" ->
                ListeningHomeworkChoiceScreen(
                    listening1Done =
                        listeningDoneForLesson(
                            "Lesson 9",
                            1
                        ),
                    listening2Done =
                        listeningDoneForLesson(
                            "Lesson 9",
                            2
                        ),
                    openListening1 = {
                        openListeningHomeworkNumber(1)
                    },
                    openListening2 = {
                        openListeningHomeworkNumber(2)
                    },
                    back = {
                        screen = "lesson"
                    }
                )

            "homework",
            "homework9_1",
            "homework9_2" -> {
                val sentences = HomeworkData.sentencesForLesson(
                    activeHomeworkLesson,
                    currentListeningNumber()
                )
                val audioResId = HomeworkData.audioResIdForLesson(
                    context,
                    activeHomeworkLesson,
                    currentListeningNumber()
                )
                Homework(
                    name = activeHomeworkLesson,
                    studentName = displayStudentName(studentName),
                    sentences = sentences,
                    audioResId = audioResId,
                    answers = answers,
                    plays = plays,
                    hints = hints,
                    firstCorrect = firstCorrect,
                    submitStep = submitStep,
                    score = score,
                    msg = message,
                    setScore = { score = it; saveCurrentAttempt() },
                    setStep = { submitStep = it; saveCurrentAttempt() },
                    setMsg = { message = it; saveCurrentAttempt() },
                    setReport = { report = it },
                    onAttemptChanged = { saveCurrentAttempt() },
                    done = {
                        markListeningDone(
                            activeHomeworkLesson,
                            currentListeningNumber()
                        )
                    },
                    back = {
                        screen =
                            if (
                                activeHomeworkLesson == "Lesson 9" &&
                                screen.startsWith("homework9_")
                            ) {
                                "listeningHomeworkChoice"
                            } else {
                                "lesson"
                            }
                    }
                )
            }

            "writtenHomework" ->
                androidx.compose.runtime.key(
                    activeHomeworkLesson,
                    "writtenHomeworkState"
                ) {
                    WrittenHomework(
                        name = activeHomeworkLesson,
                        studentName =
                            displayStudentName(studentName),
                        sentences =
                            HomeworkData.writtenSentencesForLesson(
                                activeHomeworkLesson
                            ),
                        done = {
                            markWrittenDone(
                                activeHomeworkLesson
                            )
                        },
                        back = {
                            screen = "lesson"
                        }
                    )
                }

            "spokenHomework" ->
                androidx.compose.runtime.key(
                    activeHomeworkLesson,
                    "spokenHomeworkState"
                ) {
                    SpokenHomework(
                        name = activeHomeworkLesson,
                        studentName =
                            displayStudentName(studentName),
                        sentences =
                            HomeworkData.spokenSentencesForLesson(
                                activeHomeworkLesson
                            ),
                        done = {
                            markSpokenDone(
                                activeHomeworkLesson
                            )
                        },
                        back = {
                            screen = "lesson"
                        }
                    )
                }

            "practice" ->
                androidx.compose.runtime.key(
                    activeHomeworkLesson,
                    "spokenPractice"
                ) {
                    PracticeScreen(
                        name = activeHomeworkLesson,
                        studentName =
                            displayStudentName(studentName),
                        sentences =
                            PracticeData.sentencesForLesson(
                                activeHomeworkLesson
                            ),
                        back = {
                            screen = "practiceMenu"
                        }
                    )
                }

            "practiceMenu" -> PracticeMenu(
                name = activeHomeworkLesson,
                openWritten = { openWrittenPractice() },
                openListening = { openListeningPractice() },
                openSpoken = { openSpokenPractice() },
                back = { screen = "lesson" }
            )

            "writtenPractice" ->
                androidx.compose.runtime.key(
                    activeHomeworkLesson,
                    "writtenPracticeState"
                ) {
                    WrittenPracticeScreen(
                        name = activeHomeworkLesson,
                        studentName =
                            displayStudentName(studentName),
                        sentences =
                            PracticeData.writtenSentencesForLesson(
                                activeHomeworkLesson
                            ),
                        back = {
                            screen = "practiceMenu"
                        }
                    )
                }

            "listeningPractice" ->
                androidx.compose.runtime.key(
                    activeHomeworkLesson,
                    "listeningPracticeState"
                ) {
                    ListeningPracticeScreen(
                        name = activeHomeworkLesson,
                        studentName =
                            displayStudentName(studentName),
                        sentences =
                            PracticeData.listeningSentencesForLesson(
                                activeHomeworkLesson
                            ),
                        back = {
                            screen = "practiceMenu"
                        }
                    )
                }
        }

        if (screen == "book") {
            BookScreen(
                lessonName = selectedLesson,
                back = {
                    when {
                        returnToHomeworkScreen != null ->
                            goBackToHomework()

                        returnToPracticeScreen != null ->
                            goBackToPractice()

                        else ->
                            leaveBookToLesson()
                    }
                }
            )
        }

        if (screen == "homework" || screen.startsWith("homework9_") || screen == "writtenHomework" || screen == "spokenHomework") {
            ArtButton(
                text = "Lesson",
                onClick = { openBookFromHomework(screen) },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .width(66.dp)
                    .padding(end = 4.dp, bottom = 18.dp),
                backgroundResId = R.drawable.redbutton,
                heightDp = 50,
                fontSize = 12
            )
        }

        if (screen == "practice" || screen == "writtenPractice" || screen == "listeningPractice") {
            ArtButton(
                text = "Go to lesson",
                onClick = { openBookFromPractice(screen) },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(0.68f)
                    .padding(bottom = 72.dp),
                backgroundResId = R.drawable.redbutton,
                heightDp = 54,
                fontSize = 17
            )
        }

        if (screen == "book" && returnToHomeworkScreen != null) {
            ArtButton(
                text = "Go back to homework",
                onClick = { goBackToHomework() },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(0.78f)
                    .padding(bottom = 18.dp),
                backgroundResId = R.drawable.redbutton,
                heightDp = 54,
                fontSize = 16
            )
        }

        if (screen == "book" && returnToPracticeScreen != null) {
            ArtButton(
                text = "Go back to practice",
                onClick = { goBackToPractice() },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(0.78f)
                    .padding(bottom = 18.dp),
                backgroundResId = R.drawable.redbutton,
                heightDp = 54,
                fontSize = 16
            )
        }

        BugReportOverlay(
            studentName = displayStudentName(studentName),
            lessonName = if (screen == "home") "" else activeHomeworkLesson,
            currentScreen = screen
        )
    }
}
