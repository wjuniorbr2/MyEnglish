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

    val sentences =
        lesson8SpokenPracticeSentences
            .map {
                SpokenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


object Lesson8WrittenData {

    val sentences =
        lesson8WrittenPracticeSentences
            .map {
                WrittenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


private val lesson8SpokenPracticeSentences = arrayOf(

    "Beber." to
        "To drink.",

    "Eu bebo." to
        "I drink.",

    "Eu bebi refrigerante ontem." to
        "I drank soda yesterday.",

    "Eu como carne no restaurante." to
        "I eat meat in the restaurant.",

    "Você gosta da comida?" to
        "Do you like the food?",

    "Quem bebe leite?" to
        "Who drinks milk?",

    "Ontem eu joguei tênis, hoje eu quero jogar vôlei." to
        "Yesterday I played tennis, today I want to play volleyball.",

    "Ele não estuda nesta escola." to
        "He doesn't study in this school.",

    "Precisamos terminar nossa tarefa na semana que vem." to
        "We need to finish our homework next week.",

    "Eu falei com você semana passada." to
        "I spoke with you last week.",

    "Quando você estuda em casa?" to
        "When do you study at home?",

    "Eu não comprei um carro ano passado." to
        "I didn't buy a car last year.",

    "Quantos exemplos você precisou?" to
        "How many examples did you need?",

    "Ele quis muitos exemplos." to
        "He wanted many examples.",

    "Eu comi pão e queijo no café da manhã." to
        "I ate bread and cheese for breakfast.",

    "Ela queria beber cerveja, mas eu não." to
        "She wanted to drink beer, but I didn't.",

    "Onde você foi depois da chuva?" to
        "Where did you go after the rain?",

    "O Jonathan estudou bastante, mas a Samira não." to
        "Jonathan studied a lot, but Samira didn't.",

    "De quem você gosta?" to
        "Who do you like?",

    "Ele prefere comer ovos no almoço do que na janta." to
        "He prefers to eat eggs for lunch than for dinner.",

    "O Brasil não tem brunch." to
        "Brazil doesn't have brunch.",

    "Eu quis fechar a janela à noite." to
        "I wanted to close the window at night.",

    "Onde você dormiu ontem?" to
        "Where did you sleep yesterday?",

    "Nós falamos chinês ontem, hoje queremos falar inglês." to
        "We spoke Chinese yesterday, today we want to speak English.",

    "Eu comi carne todos os dias." to
        "I ate meat every day.",

    "Ele gostou mais do que eu." to
        "He liked it more than I did.",

    "Esta loja vende arroz e feijão no almoço." to
        "This store sells rice and beans for lunch.",

    "Que coisas você estudou semana passada?" to
        "What things did you study last week?",

    "Eu não toquei violino ontem." to
        "I didn't play the violin yesterday.",

    "Aquela igreja não falava a minha língua, deixa pra lá." to
        "That church didn't speak my language, never mind."
)


private val lesson8WrittenPracticeSentences = arrayOf(

    "Comer." to
        "To eat.",

    "Eu comi." to
        "I ate.",

    "Eu bebi água ontem." to
        "I drank water yesterday.",

    "Eu comi carne no restaurante." to
        "I ate meat in the restaurant.",

    "Você gostou da comida?" to
        "Did you like the food?",

    "Quem bebeu leite?" to
        "Who drank milk?",

    "Ontem eu joguei futebol, hoje eu quero jogar basquete." to
        "Yesterday I played soccer, today I want to play basketball.",

    "Ele não estudou naquela escola." to
        "He didn't study at that school.",

    "Precisamos terminar nossa tarefa nesta semana." to
        "We need to finish our homework this week.",

    "Eu falei com você ontem." to
        "I spoke with you yesterday.",

    "Quando você estudou em casa?" to
        "When did you study at home?",

    "Eu não comprei uma casa ano passado." to
        "I didn't buy a house last year.",

    "Quantos exemplos você teve?" to
        "How many examples did you have?",

    "Ele quis muitos exemplos." to
        "He wanted a lot of examples.",

    "Eu comi pão e queijo no almoço." to
        "I ate bread and cheese for lunch.",

    "Ela queria beber vinho, mas eu não." to
        "She wanted to drink wine, but I didn't.",

    "Onde ela foi depois da chuva?" to
        "Where did she go after the rain?",

    /*
     * "very much" would sound unnatural here, so retain
     * the natural source meaning.
     */
    "O Jonathan estudou bastante, mas a Samira não." to
        "Jonathan studied a lot, but Samira didn't.",

    "De quem ela gosta?" to
        "Who does she like?",

    "Ele prefere comer ovos no café da manhã do que no brunch." to
        "He prefers to eat eggs for breakfast than for brunch.",

    "O Brasil não tem brunch?" to
        "Doesn't Brazil have brunch?",

    "Eu não quis fechar a janela à noite." to
        "I didn't want to close the window at night.",

    "Onde eles dormiram ontem?" to
        "Where did they sleep yesterday?",

    /*
     * French and German were introduced before this lesson.
     */
    "Nós falamos francês ontem, hoje queremos falar alemão." to
        "We spoke French yesterday, today we want to speak German.",

    "Eu não comi carne todos os dias." to
        "I didn't eat meat every day.",

    "Ele falou mais do que eu." to
        "He spoke more than I did.",

    "Aquela loja vende arroz e feijão na janta." to
        "That store sells rice and beans for dinner.",

    "Que língua você estudou semana passada?" to
        "What language did you study last week?",

    "Eu não toquei piano ontem." to
        "I didn't play the piano yesterday.",

    /*
     * No slash alternative was supplied for item 30.
     */
    "Aquela igreja não falava a minha língua, deixa pra lá." to
        "That church didn't speak my language, never mind."
)