package com.example.myenglish.data

import com.example.myenglish.R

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

object Lesson8ListeningData {

    val AUDIO_RES_ID = R.raw.lesson8

    val sentences = arrayOf(

        HomeworkSentence(
            "Sentence 1",
            "We don't like to eat eggs for breakfast.",
            6460,
            11265
        ),

        HomeworkSentence(
            "Sentence 2",
            "This door never opens at night, it only opens in the morning.",
            11920,
            18845
        ),

        HomeworkSentence(
            "Sentence 3",
            "Who do you need to speak with?",
            19450,
            24025
        ),

        HomeworkSentence(
            "Sentence 4",
            "Where did you play basketball last week?",
            24850,
            30095
        ),

        HomeworkSentence(
            "Sentence 5",
            "I also wanna eat in the restaurant today.",
            30680,
            36320
        ),

        HomeworkSentence(
            "Sentence 6",
            "He ate two eggs with butter.",
            37230,
            42080
        ),

        HomeworkSentence(
            "Sentence 7",
            "Dani didn't play in my school.",
            42650,
            47350
        ),

        HomeworkSentence(
            "Sentence 8",
            "They drank more beer than you at the restaurant.",
            48040,
            53445
        ),

        HomeworkSentence(
            "Sentence 9",
            "When do you have to finish this file?",
            54250,
            59595
        ),

        HomeworkSentence(
            "Sentence 10",
            "I studied Chinese yesterday with my sister.",
            60620,
            65995
        ),

        HomeworkSentence(
            "Sentence 11",
            "We didn't learn this word here.",
            66690,
            70845
        ),

        HomeworkSentence(
            "Sentence 12",
            "He liked the game last year very much.",
            71400,
            78945
        ),

        HomeworkSentence(
            "Sentence 13",
            "She wanted to go to school but he didn't.",
            79520,
            84900
        ),

        HomeworkSentence(
            "Sentence 14",
            "Next week I wanna learn English.",
            85480,
            88595
        ),

        HomeworkSentence(
            "Sentence 15",
            "Did you understand the teacher yesterday?",
            89440,
            94630
        ),

        HomeworkSentence(
            "Sentence 16",
            "Aisha doesn't come to class alone.",
            95310,
            100300
        ),

        HomeworkSentence(
            "Sentence 17",
            "I spoke with your friend at the mall.",
            100950,
            106660
        ),

        HomeworkSentence(
            "Sentence 18",
            "Did your sister like the violin room?",
            107760,
            113685
        ),

        HomeworkSentence(
            "Sentence 19",
            "Yes she did.",
            114860,
            118640
        ),

        HomeworkSentence(
            "Sentence 20",
            "I understand less words than my teacher.",
            119410,
            124230
        ),

        HomeworkSentence(
            "Sentence 21",
            "Did your car come from Brazil?",
            125050,
            130090
        ),

        HomeworkSentence(
            "Sentence 22",
            "Yes, it comes from there.",
            130760,
            135435
        ),

        HomeworkSentence(
            "Sentence 23",
            "He always ate here but today he wants to eat in the restaurant.",
            136050,
            142790
        ),

        HomeworkSentence(
            "Sentence 24",
            "How much wine does Junior wanna drink next dinner?",
            143380,
            149205
        ),

        HomeworkSentence(
            "Sentence 25",
            "Don't worry, he doesn't like it.",
            150010,
            154895
        ),

        HomeworkSentence(
            "Sentence 26",
            "My child drank a lot of water everyday.",
            155470,
            161240
        ),

        HomeworkSentence(
            "Sentence 27",
            "Next class the teacher wants to speak about beautiful and hot countries.",
            161670,
            168845
        ),

        HomeworkSentence(
            "Sentence 28",
            "Your son wanted to play the guitar in my house.",
            169550,
            176140
        ),

        HomeworkSentence(
            "Sentence 29",
            "It only ate the meat but not the rice.",
            177100,
            183125
        ),

        HomeworkSentence(
            "Sentence 30",
            "They didn't understand what I wanted to sell.",
            183790,
            188250
        )
    )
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

/*
 * Additional PRACTICE-ONLY variants from Lesson 8.
 *
 * Spoken/Written Homework keep their normal numbered pools.
 *
 * Excluded where a literal slash substitution would create
 * unnatural English or an unclear Portuguese/English pair.
 */
object Lesson8PracticeExtraData {

    val sentences = arrayOf(

        // --------------------------------------------------------
        // 1. Verb review
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Gostar.",
            "To like."
        ),

        SpokenHomeworkSentence(
            "Estudar.",
            "To study."
        ),

        SpokenHomeworkSentence(
            "Falar.",
            "To speak."
        ),

        SpokenHomeworkSentence(
            "Querer.",
            "To want."
        ),


        // --------------------------------------------------------
        // 2. Present / past forms
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu como.",
            "I eat."
        ),

        SpokenHomeworkSentence(
            "Eu gosto.",
            "I like."
        ),

        SpokenHomeworkSentence(
            "Eu gostei.",
            "I liked."
        ),

        SpokenHomeworkSentence(
            "Eu estudo.",
            "I study."
        ),

        SpokenHomeworkSentence(
            "Eu estudei.",
            "I studied."
        ),

        SpokenHomeworkSentence(
            "Eu falo.",
            "I speak."
        ),

        SpokenHomeworkSentence(
            "Eu falei.",
            "I spoke."
        ),


        // --------------------------------------------------------
        // 3. Drinks
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu bebi suco ontem.",
            "I drank juice yesterday."
        ),

        SpokenHomeworkSentence(
            "Eu bebi cerveja ontem.",
            "I drank beer yesterday."
        ),

        SpokenHomeworkSentence(
            "Eu bebi vinho ontem.",
            "I drank wine yesterday."
        ),


        // --------------------------------------------------------
        // 4. Subject / tense substitutions
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele come carne no restaurante.",
            "He eats meat in the restaurant."
        ),

        SpokenHomeworkSentence(
            "Ela come carne no restaurante.",
            "She eats meat in the restaurant."
        ),

        SpokenHomeworkSentence(
            "Eles comem carne no restaurante.",
            "They eat meat in the restaurant."
        ),


        // --------------------------------------------------------
        // 5. Like
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele gosta da comida?",
            "Does he like the food?"
        ),

        SpokenHomeworkSentence(
            "Ela gosta da comida?",
            "Does she like the food?"
        ),


        // --------------------------------------------------------
        // 6. Who
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Quem bebe cerveja?",
            "Who drinks beer?"
        ),

        SpokenHomeworkSentence(
            "Quem bebe a cerveja?",
            "Who drinks the beer?"
        ),


        // --------------------------------------------------------
        // 7. Sports / instruments
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ontem eu toquei piano, hoje eu quero tocar violino.",
            "Yesterday I played the piano, today I want to play the violin."
        ),


        // --------------------------------------------------------
        // 8. School
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele não estudou nesta escola.",
            "He didn't study in this school."
        ),


        // --------------------------------------------------------
        // 11. When
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Quando você falou em casa?",
            "When did you speak at home?"
        ),

        SpokenHomeworkSentence(
            "Quando você bebeu em casa?",
            "When did you drink at home?"
        ),


        // --------------------------------------------------------
        // 12. Buying
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu não comprei um piano ano passado.",
            "I didn't buy a piano last year."
        ),


        // --------------------------------------------------------
        // 14. Many / a lot of
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele quis muitos jantares.",
            "He wanted many dinners."
        ),

        SpokenHomeworkSentence(
            "Ele quis muitos almoços.",
            "He wanted many lunches."
        ),


        // --------------------------------------------------------
        // 15. Meals
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu comi pão e queijo no brunch.",
            "I ate bread and cheese for brunch."
        ),

        SpokenHomeworkSentence(
            "Eu comi pão e queijo na janta.",
            "I ate bread and cheese for dinner."
        ),


        // --------------------------------------------------------
        // 16. Drinks
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ela queria beber cerveja gelada, mas eu não.",
            "She wanted to drink cold beer, but I didn't."
        ),

        SpokenHomeworkSentence(
            "Ela queria beber água, mas eu não.",
            "She wanted to drink water, but I didn't."
        ),


        // --------------------------------------------------------
        // 17. Subjects
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Onde ele foi depois da chuva?",
            "Where did he go after the rain?"
        ),

        SpokenHomeworkSentence(
            "Onde nós fomos depois da chuva?",
            "Where did we go after the rain?"
        ),

        SpokenHomeworkSentence(
            "Onde eles foram depois da chuva?",
            "Where did they go after the rain?"
        ),

        SpokenHomeworkSentence(
            "Onde eu fui depois da chuva?",
            "Where did I go after the rain?"
        ),


        // --------------------------------------------------------
        // 19. Who
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "De quem ele gosta?",
            "Who does he like?"
        ),

        SpokenHomeworkSentence(
            "Quem você prefere?",
            "Who do you prefer?"
        ),


        // --------------------------------------------------------
        // 22. Wanted / needed
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu não precisei fechar a janela à noite.",
            "I didn't need to close the window at night."
        ),


        // --------------------------------------------------------
        // 23. Sleep
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Onde ele dormiu ontem?",
            "Where did he sleep yesterday?"
        ),

        SpokenHomeworkSentence(
            "Onde ela dormiu ontem?",
            "Where did she sleep yesterday?"
        ),


        // --------------------------------------------------------
        // 24. Languages
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Nós falamos espanhol ontem, hoje queremos falar francês.",
            "We spoke Spanish yesterday, today we want to speak French."
        ),

        SpokenHomeworkSentence(
            "Nós falamos alemão ontem, hoje queremos falar português.",
            "We spoke German yesterday, today we want to speak Portuguese."
        ),


        // --------------------------------------------------------
        // 26. Comparisons
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele bebeu mais do que eu.",
            "He drank more than I did."
        ),

        SpokenHomeworkSentence(
            "Ele comeu mais do que eu.",
            "He ate more than I did."
        ),

        SpokenHomeworkSentence(
            "Ele estudou mais do que eu.",
            "He studied more than I did."
        ),

        SpokenHomeworkSentence(
            "Ele queria mais do que eu.",
            "He wanted more than I did."
        ),


        // --------------------------------------------------------
        // 27. Store / meals
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Esta loja vende arroz e feijão na janta.",
            "This store sells rice and beans for dinner."
        ),

        SpokenHomeworkSentence(
            "Aquela loja vende arroz e feijão no almoço.",
            "That store sells rice and beans for lunch."
        ),


        // --------------------------------------------------------
        // 29. Instruments / sport
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu não toquei violão ontem.",
            "I didn't play the guitar yesterday."
        ),

        SpokenHomeworkSentence(
            "Eu não joguei tênis ontem.",
            "I didn't play tennis yesterday."
        )
    )
}
