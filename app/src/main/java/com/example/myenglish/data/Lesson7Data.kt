package com.example.myenglish.data

import com.example.myenglish.R

object Lesson7BookData : BookLessonData {

    override val bookAudioResId = 0

    override val alphabetAudioResId =
        Lesson1BookData.ALPHABET_AUDIO_RES_ID

    override val title =
        BookAudioItem("LESSON 7", "", 0, 0, 0, true)

    override val verbsTitle =
        BookAudioItem("VERBS", "", 0, 0, 0, true)

    override val vocabularyTitle =
        BookAudioItem("VOCABULARY", "", 0, 0, 0, true)

    override val expressionsTitle =
        BookAudioItem("EXPRESSIONS", "", 0, 0, 0, true)

    override val grammarTitle =
        BookAudioItem("GRAMMAR", "", 0, 0, 0, true)

    override val alphabetTitle =
        Lesson1BookData.alphabetTitle


    override val grammarNoteText =
        "SOME is normally used in affirmative sentences. " +
        "ANY is normally used in negative sentences and questions. " +
        "NO means none / no."


    override val grammarInfoText =
        "+ They buy some cars.\n" +
        "- They don't buy any cars.\n" +
        "- They buy no cars.\n" +
        "? Do they buy any cars?"


    override val verbs = arrayOf(

        BookAudioItem(
            "to play",
            "jogar, tocar, brincar",
            0, 0, 0, true
        ),

        BookAudioItem(
            "to sleep",
            "dormir",
            0, 0, 0, true
        ),

        BookAudioItem(
            "to buy (for)",
            "comprar (para)",
            0, 0, 0, true
        ),

        BookAudioItem(
            "to sell (to)",
            "vender (para)",
            0, 0, 0, true
        )
    )


    val nouns = arrayOf(

        BookAudioItem(
            "father / dad",
            "pai",
            0, 0, 0, true
        ),

        BookAudioItem(
            "mother / mom",
            "mãe",
            0, 0, 0, true
        ),

        BookAudioItem(
            "brother / bro",
            "irmão",
            0, 0, 0, true
        ),

        BookAudioItem(
            "sister / sis",
            "irmã",
            0, 0, 0, true
        ),

        BookAudioItem(
            "son",
            "filho",
            0, 0, 0, true
        ),

        BookAudioItem(
            "daughter",
            "filha",
            0, 0, 0, true
        ),

        BookAudioItem(
            "child / children",
            "criança(s), filho(s)",
            0, 0, 0, true
        ),

        BookAudioItem(
            "soccer / football",
            "futebol",
            0, 0, 0, true
        ),

        BookAudioItem(
            "chess",
            "xadrez",
            0, 0, 0, true
        ),

        BookAudioItem(
            "guitar",
            "violão, guitarra",
            0, 0, 0, true
        ),

        BookAudioItem(
            "soda",
            "refrigerante",
            0, 0, 0, true
        ),

        BookAudioItem(
            "pop",
            "refrigerante",
            0, 0, 0, true
        ),

        BookAudioItem(
            "soft drink",
            "refrigerante (formal)",
            0, 0, 0, true
        ),

        BookAudioItem(
            "fish",
            "peixe",
            0, 0, 0, true
        ),

        BookAudioItem(
            "teacher",
            "professor(a)",
            0, 0, 0, true
        )
    )


    /*
     * The printed book places ONLY and ALONE under ADJECTIVES.
     * In the actual lesson examples/practice, however:
     *
     * "I only sleep..."
     * "I don't work alone."
     *
     * they function adverbially. The app therefore groups those
     * uses under ADVERBS.
     */
    val adjectives = arrayOf(

        BookAudioItem(
            "happy",
            "feliz",
            0, 0, 0, true
        ),

        BookAudioItem(
            "sad",
            "triste",
            0, 0, 0, true
        ),

        BookAudioItem(
            "Chinese",
            "chinês",
            0, 0, 0, true
        ),

        BookAudioItem(
            "pop",
            "popular",
            0, 0, 0, true
        )
    )


    val adverbs = arrayOf(

        BookAudioItem(
            "only",
            "somente, só",
            0, 0, 0, true
        ),

        BookAudioItem(
            "alone",
            "sozinho, só",
            0, 0, 0, true
        ),

        BookAudioItem(
            "too",
            "também (final de frases positivas)",
            0, 0, 0, true
        ),

        BookAudioItem(
            "also",
            "também (normalmente depois do sujeito)",
            0, 0, 0, true
        )
    )


    override val vocabulary = nouns


    override val expressions = arrayOf(

        BookAudioItem(
            "on weekends",
            "nos finais de semana",
            0, 0, 0, true
        ),

        BookAudioItem(
            "on the weekend",
            "no final de semana",
            0, 0, 0, true
        )
    )


    val grammarWords = arrayOf(

        BookAudioItem(
            "some",
            "algum(a), alguns(mas), um pouco",
            0, 0, 0, true
        ),

        BookAudioItem(
            "any",
            "algum, nenhum",
            0, 0, 0, true
        ),

        BookAudioItem(
            "no",
            "nenhum",
            0, 0, 0, true
        )
    )


    override val grammarSentences = arrayOf(

        BookAudioItem(
            "They buy some cars.",
            "Eles compram alguns carros.",
            0, 0, 0, true
        ),

        BookAudioItem(
            "They don't buy any cars.",
            "Eles não compram nenhum carro.",
            0, 0, 0, true
        ),

        BookAudioItem(
            "They buy no cars.",
            "Eles não compram nenhum carro.",
            0, 0, 0, true
        ),

        BookAudioItem(
            "Do they buy any cars?",
            "Eles compram alguns carros?",
            0, 0, 0, true
        )
    )


    override val alphabet =
        Lesson1BookData.alphabet
}



object Lesson7ListeningData {

    val AUDIO_RES_ID =
        R.raw.lesson7


    /*
     * Automatically synchronized from Homework Lesson 7 MP3.
     *
     * Each range begins just before the spoken item number
     * and ends safely in the silence before the next number.
     *
     * Audio structure:
     * intro + 30 x (number + sentence)
     */
    val sentences = arrayOf(

        HomeworkSentence(
            "Sentence 1",
            "We don't buy old cars here, only new cars.",
            6450,
            11830
        ),

        HomeworkSentence(
            "Sentence 2",
            "Does he always speak Chinese with you?",
            12610,
            16970
        ),

        HomeworkSentence(
            "Sentence 3",
            "What do you sell at your house?",
            17760,
            22195
        ),

        HomeworkSentence(
            "Sentence 4",
            "We sell glasses but not cups, I'm sorry.",
            22940,
            28200
        ),

        HomeworkSentence(
            "Sentence 5",
            "Good idea. You buy the glasses, I buy the soda, and she buys the food.",
            28840,
            35020
        ),

        HomeworkSentence(
            "Sentence 6",
            "Today I sleep in your house, but tomorrow you sleep in my house.",
            35650,
            41755
        ),

        HomeworkSentence(
            "Sentence 7",
            "Excuse me, I need to buy food for my family.",
            42690,
            48065
        ),

        HomeworkSentence(
            "Sentence 8",
            "How does he write in Chinese?",
            48890,
            53050
        ),

        HomeworkSentence(
            "Sentence 9",
            "My room has a pretty table too.",
            53740,
            58365
        ),

        HomeworkSentence(
            "Sentence 10",
            "Where does your dad play chess?",
            59100,
            63985
        ),

        HomeworkSentence(
            "Sentence 11",
            "Don't sleep, work more.",
            64700,
            69220
        ),

        HomeworkSentence(
            "Sentence 12",
            "My mom and I like to read books about your country.",
            69970,
            75755
        ),

        HomeworkSentence(
            "Sentence 13",
            "Your daughter does not want to start the lesson.",
            76600,
            81595
        ),

        HomeworkSentence(
            "Sentence 14",
            "Your happy life starts now.",
            82380,
            86735
        ),

        HomeworkSentence(
            "Sentence 15",
            "I sell many good things, but not bad ones.",
            87520,
            93250
        ),

        HomeworkSentence(
            "Sentence 16",
            "A plate with rice, beans and meat on table fifteen.",
            93940,
            99800
        ),

        HomeworkSentence(
            "Sentence 17",
            "My dad reads a book, drinks a glass of wine, and after he goes to sleep.",
            100580,
            108055
        ),

        HomeworkSentence(
            "Sentence 18",
            "He likes football, but I don't.",
            108840,
            113600
        ),

        HomeworkSentence(
            "Sentence 19",
            "They also sell to your friends.",
            114460,
            119255
        ),

        HomeworkSentence(
            "Sentence 20",
            "This child studies at my school too.",
            120210,
            125275
        ),

        HomeworkSentence(
            "Sentence 21",
            "Does she sell things downtown?",
            126190,
            131280
        ),

        HomeworkSentence(
            "Sentence 22",
            "I have a handsome son.",
            132170,
            136540
        ),

        HomeworkSentence(
            "Sentence 23",
            "You don't want to sleep, drink some coffee. It works.",
            137410,
            143795
        ),

        HomeworkSentence(
            "Sentence 24",
            "He has an ugly sister, never mind.",
            144380,
            149445
        ),

        HomeworkSentence(
            "Sentence 25",
            "Don't they learn to play chess here?",
            150380,
            155450
        ),

        HomeworkSentence(
            "Sentence 26",
            "Take your time, the teacher has to drink some water now.",
            156180,
            161720
        ),

        HomeworkSentence(
            "Sentence 27",
            "Don't worry, that person doesn't speak Portuguese.",
            162580,
            168550
        ),

        HomeworkSentence(
            "Sentence 28",
            "The door opens in the morning and only closes at night.",
            169220,
            175560
        ),

        HomeworkSentence(
            "Sentence 29",
            "My dog never learns, it always plays in the house.",
            176360,
            182630
        ),

        HomeworkSentence(
            "Sentence 30",
            "Your people prefer meat than fish.",
            183620,
            187715
        )
    )
}

object Lesson7SpokenData {

    val sentences =
        lesson7SpokenPracticeSentences
            .map {
                SpokenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


object Lesson7WrittenData {

    val sentences =
        lesson7WrittenPracticeSentences
            .map {
                WrittenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


/*
 * One primary sentence for each numbered practice item
 * in the book.
 */
private val lesson7SpokenPracticeSentences = arrayOf(

    "Eles jogam futebol neste dia." to
        "They play soccer on this day.",

    "Você vende alguns carros?" to
        "Do you sell any cars?",

    "Ele não vende nenhum vinho na loja." to
        "He doesn't sell any wine in the store.",

    "Eu só durmo algumas noites." to
        "I only sleep some nights.",

    "Onde ela dorme?" to
        "Where does she sleep?",

    "Eles não vendem livros sobre ciência?" to
        "Don't they sell any books about science?",

    "Meu pai compra muitos carros." to
        "My father buys many cars.",

    "Sua mãe toca violão bem?" to
        "Does your mother play the guitar well?",

    "Meu irmão prefere brincar." to
        "My brother prefers to play.",

    "Quanto refrigerante sua irmã bebe?" to
        "How much soda does your sister drink?",

    "Ele bebe bastante refrigerante, mas só gelado." to
        "He drinks a lot of soda, but only cold.",

    "Ele não come nenhum peixe." to
        "He doesn't eat any fish.",

    "Meu professor ensina minha filha." to
        "My teacher teaches my daughter.",

    "Quantos filhos vocês têm nesta casa?" to
        "How many children do you have in this house?",

    "Nós não temos nenhum filho." to
        "We don't have any children.",

    "Seu filho joga futebol nos fins de semana?" to
        "Does your son play soccer on weekends?",

    "Eu não trabalho sozinho." to
        "I don't work alone.",

    "Sua irmã não lê livros tristes." to
        "Your sister doesn't read sad books.",

    "Como você vende isso?" to
        "How do you sell this?",

    "Ele só bebe refrigerante." to
        "He only drinks soda.",

    "Meu amigo fala chinês." to
        "My friend speaks Chinese.",

    "Você não estuda inglês sozinho?" to
        "Don't you study English alone?",

    /*
     * The source says "alguns amigos", but in this negative
     * meaning the lesson's own SOME/ANY rule requires ANY.
     */
    "Eu não estudo com nenhum amigo." to
        "I don't study with any friends.",

    "Meus amigos estudam comigo." to
        "My friends study with me.",

    "Ele não aprende chinês aqui." to
        "He doesn't learn Chinese here.",

    "Eu leio alguns livros à noite." to
        "I read some books at night."
)


/*
 * Alternate versions selected from the slash options.
 *
 * PracticeData merges Spoken + Written, so these become
 * additional practice sentences too.
 */
private val lesson7WrittenPracticeSentences = arrayOf(

    "Eles tocam violão neste dia." to
        "They play the guitar on this day.",

    "Você vende alguns carros para mim?" to
        "Do you sell any cars to me?",

    "Ele não vende nenhum vinho naquela loja." to
        "He doesn't sell any wine in that store.",

    "Eu só durmo algumas tardes." to
        "I only sleep some afternoons.",

    "Onde ela joga futebol?" to
        "Where does she play soccer?",

    "Eles não vendem livros sobre matemática?" to
        "Don't they sell any books about math?",

    "Meu pai compra carros grandes." to
        "My father buys big cars.",

    "Sua mãe joga xadrez bem?" to
        "Does your mother play chess well?",

    "Meu irmão prefere ler." to
        "My brother prefers to read.",

    "Quanto refrigerante seu filho bebe?" to
        "How much soda does your son drink?",

    "Ele bebe bastante refrigerante, mas só quente." to
        "He drinks a lot of soda, but only hot.",

    "Ele quer comer peixe." to
        "He wants to eat fish.",

    "Meu professor ensina meus filhos." to
        "My teacher teaches my children.",

    /*
     * No natural alternative was produced from the book's
     * school/city substitution without changing the intended
     * meaning, so keep this item stable.
     */
    "Quantos filhos vocês têm nesta casa?" to
        "How many children do you have in this house?",

    "Nós temos três filhos." to
        "We have three children.",

    "Seu filho joga futebol no fim de semana?" to
        "Does your son play soccer on the weekend?",

    "Eu trabalho com meu pai." to
        "I work with my father.",

    "Sua irmã não compra livros tristes." to
        "Your sister doesn't buy sad books.",

    "Como você vende aquilo?" to
        "How do you sell that?",

    "Ele bebe muito refrigerante." to
        "He drinks a lot of soda.",

    "Meus amigos falam chinês." to
        "My friends speak Chinese.",

    "Você não estuda inglês com nenhum amigo?" to
        "Don't you study English with any friends?",

    "Eu não estudo com você." to
        "I don't study with you.",

    "Meus amigos estudam na minha casa." to
        "My friends study in my house.",

    "Ele não aprende chinês na escola." to
        "He doesn't learn Chinese at school.",

    "Eu não leio nenhum livro à noite." to
        "I don't read any books at night."
)

/*
 * Additional PRACTICE-ONLY variants from the slash options
 * in the Lesson 7 book.
 *
 * These do not increase Spoken/Written Homework length.
 *
 * Deliberately excluded:
 * - 28 children: Lesson 7 has only taught numbers 1-20.
 * - awkward substitutions that do not produce a clear sentence.
 * - anything requiring grammar/vocabulary from a later lesson.
 */
object Lesson7PracticeExtraData {

    val sentences = arrayOf(

        SpokenHomeworkSentence(
            "Eles jogam xadrez neste dia.",
            "They play chess on this day."
        ),

        SpokenHomeworkSentence(
            "Você vende sua casa?",
            "Do you sell your house?"
        ),

        SpokenHomeworkSentence(
            "Ele não vende nenhum vinho nesta loja.",
            "He doesn't sell any wine in this store."
        ),

        SpokenHomeworkSentence(
            "Ele não vende nenhum vinho na casa.",
            "He doesn't sell any wine in the house."
        ),

        SpokenHomeworkSentence(
            "Eu só durmo algumas manhãs.",
            "I only sleep some mornings."
        ),

        SpokenHomeworkSentence(
            "Onde ela joga?",
            "Where does she play?"
        ),

        SpokenHomeworkSentence(
            "Eles não vendem livros sobre história?",
            "Don't they sell any books about history?"
        ),

        SpokenHomeworkSentence(
            "Meu pai compra carros todos os dias.",
            "My father buys cars every day."
        ),

        SpokenHomeworkSentence(
            "Meu pai compra carros pequenos.",
            "My father buys small cars."
        ),

        SpokenHomeworkSentence(
            "Sua mãe joga futebol bem?",
            "Does your mother play soccer well?"
        ),

        SpokenHomeworkSentence(
            "Meu irmão e minha irmã preferem brincar.",
            "My brother and sister prefer to play."
        ),

        SpokenHomeworkSentence(
            "Quanto pop sua irmã bebe?",
            "How much pop does your sister drink?"
        ),

        SpokenHomeworkSentence(
            "Quanto soft drink sua irmã bebe?",
            "How much soft drink does your sister drink?"
        ),

        SpokenHomeworkSentence(
            "Quanto refrigerante sua filha bebe?",
            "How much soda does your daughter drink?"
        ),

        SpokenHomeworkSentence(
            "Ele bebe bastante refrigerante, mas só com gelo.",
            "He drinks a lot of soda, but only with ice."
        ),

        SpokenHomeworkSentence(
            "Ele não come nenhuma carne.",
            "He doesn't eat any meat."
        ),

        SpokenHomeworkSentence(
            "Meu professor ensina meus kids.",
            "My teacher teaches my kids."
        ),

        SpokenHomeworkSentence(
            "Nós temos alguns filhos.",
            "We have some children."
        ),

        SpokenHomeworkSentence(
            "Nós temos onze filhos.",
            "We have eleven children."
        ),

        SpokenHomeworkSentence(
            "Seu filho não joga futebol nos fins de semana?",
            "Doesn't your son play soccer on weekends?"
        ),

        SpokenHomeworkSentence(
            "Eu trabalho com meu irmão.",
            "I work with my brother."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho com minha irmã.",
            "I work with my sister."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho com alguns amigos.",
            "I work with some friends."
        ),

        SpokenHomeworkSentence(
            "Sua irmã não lê livros felizes.",
            "Your sister doesn't read happy books."
        ),

        SpokenHomeworkSentence(
            "Sua irmã não vende livros tristes.",
            "Your sister doesn't sell sad books."
        ),

        SpokenHomeworkSentence(
            "Como você vende aquela coisa?",
            "How do you sell that thing?"
        ),

        SpokenHomeworkSentence(
            "Como você vende esta coisa?",
            "How do you sell this thing?"
        ),

        SpokenHomeworkSentence(
            "Ele bebe um pouco de refrigerante.",
            "He drinks some soda."
        ),

        SpokenHomeworkSentence(
            "Meus amigos querem falar chinês.",
            "My friends want to speak Chinese."
        ),

        /*
         * The source uses "alguns amigos" in a negative question.
         * Lesson 7 explicitly teaches ANY in negatives/questions,
         * so the app uses the consistent form.
         */
        SpokenHomeworkSentence(
            "Você não estuda inglês com amigos?",
            "Don't you study English with any friends?"
        ),

        SpokenHomeworkSentence(
            "Meus amigos estudam à noite.",
            "My friends study at night."
        ),

        SpokenHomeworkSentence(
            "Ele não aprende chinês lá.",
            "He doesn't learn Chinese there."
        ),

        SpokenHomeworkSentence(
            "Ele não aprende chinês na igreja.",
            "He doesn't learn Chinese in the church."
        )
    )
}
