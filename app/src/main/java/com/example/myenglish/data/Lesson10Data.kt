package com.example.myenglish.data

object Lesson10BookData : BookLessonData {
    override val bookAudioResId = 0
    override val alphabetAudioResId = Lesson1BookData.ALPHABET_AUDIO_RES_ID

    override val title = BookAudioItem("LESSON 10", "", 0, 0, 0, true)
    override val verbsTitle = BookAudioItem("VERBS", "", 0, 0, 0, true)
    override val vocabularyTitle = BookAudioItem("NOUNS", "", 0, 0, 0, true)
    override val expressionsTitle = BookAudioItem("EXPRESSIONS", "", 0, 0, 0, true)
    override val grammarTitle = BookAudioItem("THE SEVEN DAYS OF THE WEEK", "", 0, 0, 0, true)
    override val alphabetTitle = Lesson1BookData.alphabetTitle

    override val grammarNoteText =
        "THESE = estes, estas, esses, essas; plural de THIS.\n" +
        "THOSE = aqueles, aquelas; plural de THAT.\n\n" +
        "Use ON before the days of the week."

    override val grammarInfoText = grammarNoteText

    override val verbs = arrayOf(
        BookAudioItem("to start - started", "começar", 0, 0, 0, true),
        BookAudioItem("to finish - finished", "terminar", 0, 0, 0, true),
        BookAudioItem("to open - opened", "abrir", 0, 0, 0, true),
        BookAudioItem("to pee - peed", "fazer xixi", 0, 0, 0, true),
        BookAudioItem("to poop - pooped", "fazer cocô", 0, 0, 0, true),
        BookAudioItem("to wash - washed", "lavar", 0, 0, 0, true)
    )

    val nouns = arrayOf(
        BookAudioItem("bathroom", "banheiro (com chuveiro)", 0, 0, 0, true),
        BookAudioItem("sink", "pia, tanque (de roupa)", 0, 0, 0, true),
        BookAudioItem("cash", "dinheiro, em dinheiro", 0, 0, 0, true),
        BookAudioItem("restroom", "banheiro (sem chuveiro)", 0, 0, 0, true),
        BookAudioItem("towel", "toalha", 0, 0, 0, true),
        BookAudioItem("dollar", "dólar", 0, 0, 0, true),
        BookAudioItem("toilet", "vaso sanitário, banheiro", 0, 0, 0, true),
        BookAudioItem("roommate", "colega de quarto", 0, 0, 0, true),
        BookAudioItem("husband", "marido", 0, 0, 0, true),
        BookAudioItem("shower", "banho", 0, 0, 0, true),
        BookAudioItem("money", "dinheiro", 0, 0, 0, true),
        BookAudioItem("wife", "esposa", 0, 0, 0, true)
    )

    val demonstrativePronouns = arrayOf(
        BookAudioItem(
            "these",
            "estes, estas, esses, essas (plural of this)",
            0, 0, 0, true
        ),
        BookAudioItem(
            "those",
            "aqueles, aquelas (plural of that)",
            0, 0, 0, true
        )
    )

    val adjectives = arrayOf(
        BookAudioItem("large", "grande", 0, 0, 0, true),
        BookAudioItem("little", "pequeno, diminutivo", 0, 0, 0, true),
        BookAudioItem("clean", "limpo, limpar", 0, 0, 0, true),
        BookAudioItem("dirty", "sujo", 0, 0, 0, true),
        BookAudioItem("wet", "molhado, molhar", 0, 0, 0, true),
        BookAudioItem("dry", "seco", 0, 0, 0, true)
    )

    override val vocabulary = nouns

    override val expressions = arrayOf(
        BookAudioItem(
            "to take a shower",
            "tomar banho (de chuveiro)",
            0, 0, 0, true
        ),
        BookAudioItem(
            "to take a bath",
            "tomar banho (de banheira)",
            0, 0, 0, true
        ),
        BookAudioItem(
            "to take a piss / to piss",
            "mijar",
            0, 0, 0, true
        ),
        BookAudioItem(
            "to take a shit / to shit",
            "cagar",
            0, 0, 0, true
        )
    )

    val daysOfWeek = arrayOf(
        BookAudioItem("on Monday", "na segunda-feira", 0, 0, 0, true),
        BookAudioItem("on Tuesday", "na terça-feira", 0, 0, 0, true),
        BookAudioItem("on Wednesday", "na quarta-feira", 0, 0, 0, true),
        BookAudioItem("on Thursday", "na quinta-feira", 0, 0, 0, true),
        BookAudioItem("on Friday", "na sexta-feira", 0, 0, 0, true),
        BookAudioItem("on Saturday", "no sábado", 0, 0, 0, true),
        BookAudioItem("on Sunday", "no domingo", 0, 0, 0, true)
    )

    override val grammarSentences = daysOfWeek

    override val alphabet = Lesson1BookData.alphabet
}

object Lesson10SpokenData {

    val sentences =
        lesson10SpokenPracticeSentences
            .map {
                SpokenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


object Lesson10WrittenData {

    val sentences =
        lesson10WrittenPracticeSentences
            .map {
                WrittenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


private val lesson10SpokenPracticeSentences = arrayOf(

    "Você bebe." to
        "You drink.",

    "Ele bebe." to
        "He drinks.",

    "Eu bebi." to
        "I drank.",

    "Eu trabalho na segunda." to
        "I work on Monday.",

    "Eu preciso ir ao banheiro agora." to
        "I need to go to the bathroom now.",

    "Ele compra carros limpos." to
        "He buys clean cars.",

    "Você foi ao banheiro?" to
        "Did you go to the bathroom?",

    "Eu lavei a comida na pia." to
        "I washed the food in the sink.",

    "Quanto dinheiro você tinha?" to
        "How much money did you have?",

    "Você lavou as toalhas no sábado?" to
        "Did you wash the towels on Saturday?",

    "Seu filho fez xixi no banheiro?" to
        "Did your son pee in the bathroom?",

    "Você faz cocô todos os dias?" to
        "Do you poop every day?",

    "Meu amigo precisa comprar uma patente nova." to
        "My friend needs to buy a new toilet.",

    "Meu colega de quarto só faz xixi em patente limpa." to
        "My roommate only pees in a clean toilet.",

    "Eu falei com o marido dela na terça." to
        "I spoke with her husband on Tuesday.",

    "Estes dólares compram aquela casa." to
        "These dollars buy that house.",

    "Lave o carro grande dele por favor." to
        "Wash his large car, please.",

    "Ele não comprou aquele carrinho." to
        "He didn't buy that little car.",

    "Nós dormimos com toalhas molhadas." to
        "We sleep with wet towels.",

    "Precisamos de toalhas secas." to
        "We need dry towels.",

    "O chefe não quer banheiros sujos na loja." to
        "The boss doesn't want dirty restrooms in the store.",

    "Vá ao banheiro e tome um banho." to
        "Go to the bathroom and take a shower.",

    "Merda! Ele não limpou o banheiro sujo." to
        "Shit! He didn't clean the dirty bathroom."
)


private val lesson10WrittenPracticeSentences = arrayOf(

    /*
     * The early items in the source are conjugation substitution
     * drills. Use newly learned Lesson 10 verbs here.
     */
    "Você começa." to
        "You start.",

    "Ele termina." to
        "He finishes.",

    "Eu abri." to
        "I opened.",

    "Eu trabalho na quarta." to
        "I work on Wednesday.",

    "Eu preciso ir ao banheiro sem chuveiro agora." to
        "I need to go to the restroom now.",

    "Ele precisa comprar carros limpos." to
        "He needs to buy clean cars.",

    "Você precisou ir ao banheiro?" to
        "Did you need to go to the bathroom?",

    "Eu não lavei a comida na pia." to
        "I didn't wash the food in the sink.",

    "Quanto dinheiro em espécie você tinha?" to
        "How much cash did you have?",

    "Você lavou o carro no sábado?" to
        "Did you wash the car on Saturday?",

    "Seu filho fez cocô no banheiro?" to
        "Did your son poop in the bathroom?",

    "Ela faz xixi todos os dias?" to
        "Does she pee every day?",

    "Meu amigo precisa comprar uma patente boa." to
        "My friend needs to buy a good toilet.",

    "Meu colega de quarto só faz cocô em patente limpa." to
        "My roommate only poops in a clean toilet.",

    "Eu quero falar com o marido dela na terça." to
        "I want to speak with her husband on Tuesday.",

    "Aqueles dólares compram aquela casa." to
        "Those dollars buy that house.",

    "Lave nosso carro grande, por favor." to
        "Wash our large car, please.",

    "Vocês compraram aquele carrinho?" to
        "Did you buy that little car?",

    "Nós dormimos no quarto." to
        "We sleep in the room.",

    "Precisamos de toalhas limpas." to
        "We need clean towels.",

    "O chefe não quer banheiros sem chuveiro sujos na loja." to
        "The boss doesn't want dirty restrooms in the store.",

    "Vá ao banheiro e tome um banho de banheira." to
        "Go to the bathroom and take a bath.",

    "Merda! Ele não limpou a patente suja." to
        "Shit! He didn't clean the dirty toilet."
)