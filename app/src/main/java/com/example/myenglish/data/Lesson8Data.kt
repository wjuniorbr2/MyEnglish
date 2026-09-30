package com.example.myenglish.data

object Lesson8BookData : BookLessonData {
    override val bookAudioResId = 0
    override val alphabetAudioResId = Lesson1BookData.ALPHABET_AUDIO_RES_ID

    override val title = BookAudioItem("LESSON 8", "", 0, 0, 0, true)
    override val verbsTitle = BookAudioItem("VERBS", "", 0, 0, 0, true)
    override val vocabularyTitle = BookAudioItem("NOUNS", "", 0, 0, 0, true)
    override val expressionsTitle = BookAudioItem("EXPRESSIONS", "", 0, 0, 0, true)
    override val grammarTitle = BookAudioItem("GRAMMAR", "", 0, 0, 0, true)
    override val alphabetTitle = Lesson1BookData.alphabetTitle

    override val grammarNoteText =
        "DO e DOES são usados no presente. DID é usado para o passado. Nas frases positivas o verbo aparece no passado. Depois de DID ou DIDN'T, o verbo volta à forma normal."

    override val grammarInfoText =
        "+ I drove.\n" +
        "- I didn't drive.\n" +
        "? Did I drive?\n" +
        "?- Didn't I drive?"

    override val verbs = arrayOf(
        BookAudioItem("to drink - drank - drunk", "beber", 0, 0, 0, true),
        BookAudioItem("to eat - ate - eaten", "comer", 0, 0, 0, true),
        BookAudioItem("to like - liked", "gostar", 0, 0, 0, true),
        BookAudioItem("to study - studied", "estudar", 0, 0, 0, true),
        BookAudioItem("to speak - spoke - spoken", "falar", 0, 0, 0, true),
        BookAudioItem("to want - wanted", "querer", 0, 0, 0, true)
    )

    val nouns = arrayOf(
        BookAudioItem("restaurant", "restaurante", 0, 0, 0, true),
        BookAudioItem("volleyball", "vôlei", 0, 0, 0, true),
        BookAudioItem("piano", "piano", 0, 0, 0, true),
        BookAudioItem("tennis", "tênis (esporte)", 0, 0, 0, true),
        BookAudioItem("basketball", "basquete", 0, 0, 0, true),
        BookAudioItem("violin", "violino", 0, 0, 0, true)
    )

    val adjectives = arrayOf(
        BookAudioItem("every", "todo(s), cada", 0, 0, 0, true),
        BookAudioItem("next", "próximo, que vem, seguinte", 0, 0, 0, true),
        BookAudioItem("last", "passado, último", 0, 0, 0, true)
    )

    val interrogativePronouns = arrayOf(
        BookAudioItem("Who", "quem", 0, 0, 0, true),
        BookAudioItem("When", "quando", 0, 0, 0, true)
    )

    override val vocabulary = nouns

    override val expressions = arrayOf(
        BookAudioItem("for breakfast", "no/para o café da manhã", 0, 0, 0, true),
        BookAudioItem("for brunch", "no/para o brunch", 0, 0, 0, true),
        BookAudioItem("for lunch", "no/para o almoço", 0, 0, 0, true),
        BookAudioItem("for dinner", "no/para o jantar", 0, 0, 0, true),
        BookAudioItem("to have lunch", "almoçar", 0, 0, 0, true),
        BookAudioItem("to have dinner", "jantar", 0, 0, 0, true)
    )

    override val grammarSentences = arrayOf(
        BookAudioItem("I studied.", "Eu estudei.", 0, 0, 0, true),
        BookAudioItem("I didn't study.", "Eu não estudei.", 0, 0, 0, true),
        BookAudioItem("Did you study?", "Você estudou?", 0, 0, 0, true),
        BookAudioItem("Didn't you study?", "Você não estudou?", 0, 0, 0, true)
    )

    override val alphabet = Lesson1BookData.alphabet
}

object Lesson8SpokenData {
    val sentences = lesson8PracticeSentences.map {
        SpokenHomeworkSentence(it.first, it.second)
    }.toTypedArray()
}

object Lesson8WrittenData {
    val sentences = lesson8PracticeSentences.map {
        WrittenHomeworkSentence(it.first, it.second)
    }.toTypedArray()
}

private val lesson8PracticeSentences = arrayOf(
    "Eu bebi refrigerante ontem." to "I drank soda yesterday.",
    "Eu como carne no restaurante." to "I eat meat in the restaurant.",
    "Você gosta da comida?" to "Do you like the food?",
    "Quem bebe leite?" to "Who drinks milk?",
    "Ontem eu joguei tênis, hoje eu quero jogar vôlei." to "Yesterday I played tennis, today I want to play volleyball.",
    "Ele não estuda nesta escola." to "He doesn't study in this school.",
    "Precisamos terminar nossa tarefa na semana que vem." to "We need to finish our homework next week.",
    "Eu falei com você semana passada." to "I spoke with you last week.",
    "Quando você estuda em casa?" to "When do you study at home?",
    "Eu não comprei um carro ano passado." to "I didn't buy a car last year.",
    "Quantos exemplos você precisou?" to "How many examples did you need?",
    "Ele quis muitos exemplos." to "He wanted many examples.",
    "Eu comi pão e queijo no café da manhã." to "I ate bread and cheese for breakfast.",
    "Ela queria beber cerveja, mas eu não." to "She wanted to drink beer, but I didn't.",
    "Onde você foi depois da chuva?" to "Where did you go after the rain?",
    "O Jonathan estudou bastante, mas a Samira não." to "Jonathan studied a lot, but Samira didn't.",
    "De quem você gosta?" to "Who do you like?",
    "Ele prefere comer ovos no almoço do que na janta." to "He prefers to eat eggs for lunch than for dinner.",
    "O Brasil não tem brunch." to "Brazil doesn't have brunch.",
    "Eu quis fechar a janela à noite." to "I wanted to close the window at night.",
    "Onde você dormiu ontem?" to "Where did you sleep yesterday?",
    "Nós falamos chinês ontem, hoje queremos falar inglês." to "We spoke Chinese yesterday, today we want to speak English.",
    "Eu comi carne todos os dias." to "I ate meat every day.",
    "Ele gostou mais do que eu." to "He liked it more than I did.",
    "Esta loja vende arroz e feijão no almoço." to "This store sells rice and beans for lunch.",
    "Que coisas você estudou semana passada?" to "What things did you study last week?",
    "Eu não toquei violino ontem." to "I didn't play the violin yesterday.",
    "Aquela igreja não falava a minha língua, deixa pra lá." to "That church didn't speak my language, never mind."
)