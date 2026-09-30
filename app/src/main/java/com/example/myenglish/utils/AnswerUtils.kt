package com.example.myenglish.utils

import java.util.Locale

fun cleanAnswer(text: String): String {
    return text
        .lowercase(Locale.ROOT)
        .replace('\u2019', '\'')
        .replace('\u2018', '\'')
        .replace("wanna", "want to")
        .replace("thanks", "thank you")
        .replace("don't", "do not")
        .replace("doesn't", "does not")
        .replace("didn't", "did not")
        .replace("i'm", "i am")
        .replace("you're", "you are")
        .replace("it's", "it is")
        .replace("that's", "that is")
        .replace(Regex("[^a-z0-9 ]"), " ")
        .replace(Regex("\\s+"), " ")
        .trim()
}

fun canonicalAnswer(text: String): String {
    return cleanAnswer(text)

        // Lesson 7 family vocabulary
        .replace(Regex("\\bdad\\b"), "father")
        .replace(Regex("\\bmom\\b"), "mother")
        .replace(Regex("\\bbro\\b"), "brother")
        .replace(Regex("\\bsis\\b"), "sister")

        // Vocabulary alternatives explicitly taught
        .replace(Regex("\\bsoft drink\\b"), "soda")
        .replace(Regex("\\bpop\\b"), "soda")
        .replace(Regex("\\bfootball\\b"), "soccer")
        .replace(Regex("\\bbike\\b"), "bicycle")

        // Natural location alternatives accepted for these learned contexts
        .replace(Regex("\\bat the store\\b"), "in the store")
        .replace(Regex("\\bat this store\\b"), "in this store")
        .replace(Regex("\\bat that store\\b"), "in that store")
        .replace(Regex("\\bat the restaurant\\b"), "in the restaurant")
        .replace(Regex("\\bat this restaurant\\b"), "in this restaurant")
        .replace(Regex("\\bat that restaurant\\b"), "in that restaurant")
        .replace(Regex("\\bat a restaurant\\b"), "in a restaurant")

        .replace(Regex("\\bat this school\\b"), "in this school")
        .replace(Regex("\\bat that school\\b"), "in that school")
        .replace(Regex("\\bat the school\\b"), "in the school")

        .replace(Regex("\\s+"), " ")
        .trim()
}

fun isCorrectAnswer(
    userAnswer: String,
    correctAnswer: String
): Boolean {
    return canonicalAnswer(userAnswer) ==
        canonicalAnswer(correctAnswer)
}

data class AnswerFeedbackSpan(
    val start: Int,
    val endExclusive: Int,
    val correct: Boolean,
    val missingBefore: Int
)

data class AnswerFeedback(
    val spans: List<AnswerFeedbackSpan>,
    val missingAfter: Int
)


/*
 * Provides word-level feedback using EXACTLY the same
 * normalization rules as isCorrectAnswer().
 *
 * This means an otherwise-wrong sentence does NOT suddenly
 * mark these as wrong:
 *
 * dad / father
 * mom / mother
 * don't / do not
 * doesn't / does not
 * didn't / did not
 * soda / pop / soft drink
 * bike / bicycle
 * football / soccer
 * accepted in/at location alternatives
 */
fun analyzeAnswerFeedback(
    answer: String,
    expected: String
): AnswerFeedback {

    val userCanonical =
        canonicalAnswer(answer)
            .split(" ")
            .filter { it.isNotBlank() }

    val expectedCanonical =
        canonicalAnswer(expected)
            .split(" ")
            .filter { it.isNotBlank() }


    // --------------------------------------------------------
    // LCS alignment of the canonical forms.
    // This keeps correct words correct even when another word
    // is inserted, omitted or replaced.
    // --------------------------------------------------------

    val m = userCanonical.size
    val n = expectedCanonical.size

    val dp =
        Array(m + 1) {
            IntArray(n + 1)
        }

    var i = m - 1

    while (i >= 0) {

        var j = n - 1

        while (j >= 0) {

            dp[i][j] =
                if (
                    userCanonical[i] ==
                    expectedCanonical[j]
                ) {
                    1 + dp[i + 1][j + 1]
                } else {
                    maxOf(
                        dp[i + 1][j],
                        dp[i][j + 1]
                    )
                }

            j--
        }

        i--
    }


    val userToExpected =
        IntArray(m) { -1 }

    i = 0
    var j = 0

    while (
        i < m &&
        j < n
    ) {

        if (
            userCanonical[i] ==
            expectedCanonical[j]
        ) {

            userToExpected[i] = j

            i++
            j++

        } else if (
            dp[i + 1][j] >=
            dp[i][j + 1]
        ) {

            i++

        } else {

            j++
        }
    }


    // --------------------------------------------------------
    // Recover visible word ranges from exactly what the student
    // typed / Android heard.
    // --------------------------------------------------------

    val wordRegex =
        Regex(
            """[A-Za-z0-9]+(?:['\u2019][A-Za-z0-9]+)?"""
        )

    val rawRanges =
        wordRegex
            .findAll(answer)
            .map {
                it.range.first until
                    (it.range.last + 1)
            }
            .toList()


    /*
     * These alternatives span multiple visible words.
     * They need to remain one display unit so, for example,
     * "soft drink" can correspond to canonical "soda".
     */
    val multiWordAlternatives =
        setOf(
            "soft drink",

            "at the store",
            "at this store",
            "at that store",

            "at the restaurant",
            "at this restaurant",
            "at that restaurant",
            "at a restaurant",

            "at this school",
            "at that school",
            "at the school"
        )


    data class VisibleUnit(
        val start: Int,
        val endExclusive: Int,
        val canonicalStart: Int,
        val canonicalCount: Int
    )


    val units =
        mutableListOf<VisibleUnit>()

    var rawIndex = 0
    var canonicalCursor = 0


    while (rawIndex < rawRanges.size) {

        var groupSize = 1


        // Try the known three-word alternatives first.
        if (rawIndex + 2 < rawRanges.size) {

            val candidate =
                answer.substring(
                    rawRanges[rawIndex].first,
                    rawRanges[rawIndex + 2].last + 1
                )

            if (
                cleanAnswer(candidate) in
                multiWordAlternatives
            ) {
                groupSize = 3
            }
        }


        // Then two-word alternatives such as "soft drink".
        if (
            groupSize == 1 &&
            rawIndex + 1 < rawRanges.size
        ) {

            val candidate =
                answer.substring(
                    rawRanges[rawIndex].first,
                    rawRanges[rawIndex + 1].last + 1
                )

            if (
                cleanAnswer(candidate) in
                multiWordAlternatives
            ) {
                groupSize = 2
            }
        }


        val start =
            rawRanges[rawIndex].first

        val endExclusive =
            rawRanges[
                rawIndex + groupSize - 1
            ].last + 1


        val visibleText =
            answer.substring(
                start,
                endExclusive
            )


        /*
         * A contraction can be one visible word and two canonical
         * words, e.g. "doesn't" -> "does not".
         *
         * A taught synonym can do the opposite:
         * "soft drink" -> "soda".
         */
        val canonicalCount =
            canonicalAnswer(visibleText)
                .split(" ")
                .count {
                    it.isNotBlank()
                }
                .coerceAtLeast(1)


        units.add(
            VisibleUnit(
                start = start,
                endExclusive = endExclusive,
                canonicalStart = canonicalCursor,
                canonicalCount = canonicalCount
            )
        )


        canonicalCursor += canonicalCount
        rawIndex += groupSize
    }


    // --------------------------------------------------------
    // Convert canonical alignment back to visible spans.
    // --------------------------------------------------------

    val spans =
        mutableListOf<AnswerFeedbackSpan>()

    var expectedCursor = 0


    units.forEach { unit ->

        val canonicalIndexes =
            (unit.canonicalStart until
                minOf(
                    unit.canonicalStart +
                        unit.canonicalCount,
                    userToExpected.size
                )
            ).toList()


        val mappedExpected =
            canonicalIndexes
                .map {
                    userToExpected[it]
                }
                .filter {
                    it >= 0
                }


        val allMatched =
            canonicalIndexes.isNotEmpty() &&
            mappedExpected.size ==
                canonicalIndexes.size


        val missingBefore =
            if (mappedExpected.isNotEmpty()) {

                (
                    mappedExpected.first() -
                    expectedCursor
                ).coerceAtLeast(0)

            } else {
                0
            }


        if (mappedExpected.isNotEmpty()) {

            expectedCursor =
                maxOf(
                    expectedCursor,
                    mappedExpected.last() + 1
                )
        }


        spans.add(
            AnswerFeedbackSpan(
                start = unit.start,
                endExclusive =
                    unit.endExclusive,
                correct = allMatched,
                missingBefore =
                    missingBefore
            )
        )
    }


    return AnswerFeedback(
        spans = spans,
        missingAfter =
            (
                expectedCanonical.size -
                expectedCursor
            ).coerceAtLeast(0)
    )
}
