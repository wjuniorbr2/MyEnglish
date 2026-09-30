package com.example.myenglish.data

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