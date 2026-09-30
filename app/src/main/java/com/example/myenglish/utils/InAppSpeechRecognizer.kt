package com.example.myenglish.utils

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext

@Composable
fun rememberInAppSpeechRecognizer(
    onResult: (String) -> Unit,
    onError: (String) -> Unit,
    onListeningChanged: (Boolean) -> Unit
): InAppSpeechRecognizer {

    val context = LocalContext.current
    val latestResult = rememberUpdatedState(onResult)
    val latestError = rememberUpdatedState(onError)
    val latestListeningChanged =
        rememberUpdatedState(onListeningChanged)

    val recognizer = remember(context) {
        InAppSpeechRecognizer(
            context = context.applicationContext,
            onResult = { latestResult.value(it) },
            onError = { latestError.value(it) },
            onListeningChanged = {
                latestListeningChanged.value(it)
            }
        )
    }

    DisposableEffect(recognizer) {
        onDispose {
            recognizer.destroy()
        }
    }

    return recognizer
}


class InAppSpeechRecognizer(
    private val context: Context,
    private val onResult: (String) -> Unit,
    private val onError: (String) -> Unit,
    private val onListeningChanged: (Boolean) -> Unit
) {

    private val handler =
        Handler(Looper.getMainLooper())

    private var speechRecognizer: SpeechRecognizer? = null

    /*
     * listening = UI session state.
     *
     * Android itself may stop an individual recognition pass
     * after about one second of silence. We intentionally keep
     * the student's SESSION alive and begin another pass.
     */
    private var listening = false
    private var sessionActive = false
    private var finishRequested = false
    private var ignoreCallbacks = false
    private var destroyed = false

    private val segments =
        mutableListOf<String>()


    fun start() {

        if (
            !SpeechRecognizer
                .isRecognitionAvailable(context)
        ) {
            onError(
                "Speech recognition is not available on this device."
            )
            return
        }

        if (sessionActive) return

        destroyed = false
        ignoreCallbacks = false
        finishRequested = false
        sessionActive = true

        segments.clear()

        setListening(true)

        startRecognitionPass()
    }


    /*
     * Called by the visible "I'm finished" button.
     */
    fun finish() {

        if (!sessionActive) return

        finishRequested = true

        try {
            speechRecognizer?.stopListening()
        } catch (_: Exception) {
            finishWithAccumulatedText()
            return
        }

        /*
         * Some recognizers fail to send a final callback after
         * stopListening(). Do not leave the student stuck.
         */
        handler.postDelayed(
            {
                if (
                    sessionActive &&
                    finishRequested
                ) {
                    finishWithAccumulatedText()
                }
            },
            1800L
        )
    }


    fun cancel() {

        handler.removeCallbacksAndMessages(null)

        sessionActive = false
        finishRequested = false
        ignoreCallbacks = true

        try {
            speechRecognizer?.cancel()
        } catch (_: Exception) {
        }

        segments.clear()
        setListening(false)
    }


    fun destroy() {

        destroyed = true
        cancel()

        try {
            speechRecognizer?.destroy()
        } catch (_: Exception) {
        }

        speechRecognizer = null
    }


    private fun recognizer(): SpeechRecognizer {

        return speechRecognizer
            ?: SpeechRecognizer
                .createSpeechRecognizer(context)
                .also {
                    speechRecognizer = it
                    it.setRecognitionListener(listener)
                }
    }


    private fun recognitionIntent(): Intent {

        return Intent(
            RecognizerIntent.ACTION_RECOGNIZE_SPEECH
        ).apply {

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                "en-US"
            )

            putExtra(
                RecognizerIntent.EXTRA_PARTIAL_RESULTS,
                true
            )

            /*
             * Engines that honor these settings can remain
             * continuously open for about five seconds.
             *
             * Engines that ignore them are handled by the
             * automatic restart logic below.
             */
            putExtra(
                RecognizerIntent
                    .EXTRA_SPEECH_INPUT_COMPLETE_SILENCE_LENGTH_MILLIS,
                5000L
            )

            putExtra(
                RecognizerIntent
                    .EXTRA_SPEECH_INPUT_POSSIBLY_COMPLETE_SILENCE_LENGTH_MILLIS,
                5000L
            )

            putExtra(
                RecognizerIntent
                    .EXTRA_SPEECH_INPUT_MINIMUM_LENGTH_MILLIS,
                1500L
            )
        }
    }


    private fun startRecognitionPass() {

        if (
            destroyed ||
            !sessionActive ||
            finishRequested
        ) {
            return
        }

        try {

            recognizer().startListening(
                recognitionIntent()
            )

        } catch (_: Exception) {

            /*
             * SpeechRecognizer can still be releasing the
             * preceding pass. Retry instead of ending the
             * student's session.
             */
            handler.postDelayed(
                {
                    if (
                        sessionActive &&
                        !finishRequested &&
                        !destroyed
                    ) {
                        startRecognitionPass()
                    }
                },
                350L
            )
        }
    }


    private fun scheduleNextPass() {

        if (
            !sessionActive ||
            finishRequested ||
            destroyed
        ) {
            return
        }

        handler.postDelayed(
            {
                startRecognitionPass()
            },
            250L
        )
    }


    private fun addSegment(text: String) {

        val cleaned = text.trim()

        if (cleaned.isBlank()) return

        /*
         * Avoid an occasional duplicate final callback from
         * being appended twice.
         */
        if (
            segments.lastOrNull()
                ?.equals(
                    cleaned,
                    ignoreCase = true
                ) == true
        ) {
            return
        }

        segments.add(cleaned)
    }


    private fun finishWithAccumulatedText() {

        if (!sessionActive) return

        handler.removeCallbacksAndMessages(null)

        sessionActive = false
        finishRequested = false

        setListening(false)

        val finalText =
            segments
                .joinToString(" ")
                .replace(
                    Regex("\\s+"),
                    " "
                )
                .trim()

        segments.clear()

        if (finalText.isBlank()) {
            onError(
                "The microphone did not catch the sentence. Try again."
            )
        } else {
            onResult(finalText)
        }
    }


    private fun failSession(message: String) {

        handler.removeCallbacksAndMessages(null)

        sessionActive = false
        finishRequested = false

        segments.clear()

        setListening(false)

        onError(message)
    }


    private fun setListening(value: Boolean) {

        if (listening == value) return

        listening = value
        onListeningChanged(value)
    }


    private val listener =
        object : RecognitionListener {

            override fun onReadyForSpeech(
                params: Bundle?
            ) {
                /*
                 * Keep the UI in listening state for the whole
                 * student session, not just this Android pass.
                 */
                if (sessionActive) {
                    setListening(true)
                }
            }

            override fun onBeginningOfSpeech() = Unit

            override fun onRmsChanged(
                rmsdB: Float
            ) = Unit

            override fun onBufferReceived(
                buffer: ByteArray?
            ) = Unit

            override fun onEndOfSpeech() = Unit

            override fun onPartialResults(
                partialResults: Bundle?
            ) = Unit

            override fun onEvent(
                eventType: Int,
                params: Bundle?
            ) = Unit


            override fun onResults(
                results: Bundle?
            ) {

                if (
                    ignoreCallbacks ||
                    destroyed
                ) {
                    ignoreCallbacks = false
                    return
                }

                val text =
                    results
                        ?.getStringArrayList(
                            SpeechRecognizer
                                .RESULTS_RECOGNITION
                        )
                        ?.firstOrNull()
                        ?.trim()
                        ?: ""

                addSegment(text)

                if (finishRequested) {
                    finishWithAccumulatedText()
                } else {
                    /*
                     * Android decided the student paused.
                     * We do NOT finish. Start another pass.
                     */
                    scheduleNextPass()
                }
            }


            override fun onError(
                error: Int
            ) {

                if (
                    ignoreCallbacks ||
                    destroyed
                ) {
                    ignoreCallbacks = false
                    return
                }

                if (!sessionActive) return

                /*
                 * During an active student session, ordinary
                 * silence/no-match means "keep waiting", not
                 * "the student is finished".
                 */
                if (!finishRequested) {

                    when (error) {

                        SpeechRecognizer.ERROR_NO_MATCH,
                        SpeechRecognizer.ERROR_SPEECH_TIMEOUT,
                        SpeechRecognizer.ERROR_CLIENT,
                        SpeechRecognizer.ERROR_RECOGNIZER_BUSY -> {
                            scheduleNextPass()
                            return
                        }
                    }
                }

                /*
                 * If Finish was pressed between Android passes,
                 * submit everything already accumulated.
                 */
                if (
                    finishRequested &&
                    segments.isNotEmpty()
                ) {
                    finishWithAccumulatedText()
                    return
                }

                failSession(
                    errorMessage(error)
                )
            }
        }
}


private fun errorMessage(
    error: Int
): String {

    return when (error) {

        SpeechRecognizer.ERROR_AUDIO ->
            "The microphone had an audio problem. Try again."

        SpeechRecognizer.ERROR_CLIENT ->
            "The microphone stopped too early. Try again."

        SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
            "Microphone permission is needed."

        SpeechRecognizer.ERROR_NETWORK,
        SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
            "Speech recognition needs internet right now. Try again."

        SpeechRecognizer.ERROR_NO_MATCH ->
            "The microphone did not catch the sentence. Try again."

        SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
            "The microphone is already listening. Try again in a moment."

        SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
            "The microphone heard silence. Try again."

        SpeechRecognizer.ERROR_SERVER ->
            "Speech recognition had a server problem. Try again."

        else ->
            "Speech recognition stopped. Try again."
    }
}