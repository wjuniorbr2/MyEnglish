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

private fun normalizeLearnedAlternatives(text: String): String {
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
    return normalizeLearnedAlternatives(userAnswer) ==
        normalizeLearnedAlternatives(correctAnswer)
}