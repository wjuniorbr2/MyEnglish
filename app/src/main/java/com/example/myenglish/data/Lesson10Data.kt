package com.example.myenglish.data

import com.example.myenglish.R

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

object Lesson10ListeningData {

    val AUDIO_RES_ID = R.raw.lesson10

    val sentences = arrayOf(

        HomeworkSentence(
            "Sentence 1",
            "He needs to work with me on Thursday.",
            6400,
            11370
        ),

        HomeworkSentence(
            "Sentence 2",
            "Where did he go on Sunday?",
            12250,
            16395
        ),

        HomeworkSentence(
            "Sentence 3",
            "I washed my dirty car last month.",
            17150,
            22350
        ),

        HomeworkSentence(
            "Sentence 4",
            "Did she go very far?",
            23160,
            27300
        ),

        HomeworkSentence(
            "Sentence 5",
            "I read a very large book with Chinese words.",
            28030,
            34140
        ),

        HomeworkSentence(
            "Sentence 6",
            "We don't need to buy a new table, we have ours.",
            34780,
            39965
        ),

        HomeworkSentence(
            "Sentence 7",
            "John prefers to wash the plates in the sink.",
            40540,
            46730
        ),

        HomeworkSentence(
            "Sentence 8",
            "Who cleans the restroom in this restaurant?",
            47800,
            52780
        ),

        HomeworkSentence(
            "Sentence 9",
            "Does she have cash to buy this large house?",
            53590,
            59325
        ),

        HomeworkSentence(
            "Sentence 10",
            "No, she only has money for the little one.",
            60480,
            66070
        ),

        HomeworkSentence(
            "Sentence 11",
            "They only sell towels here.",
            67010,
            71825
        ),

        HomeworkSentence(
            "Sentence 12",
            "These houses have many windows and doors.",
            72700,
            77315
        ),

        HomeworkSentence(
            "Sentence 13",
            "We came from our house to this restaurant.",
            77930,
            83200
        ),

        HomeworkSentence(
            "Sentence 14",
            "See ya, I need to take a shower now.",
            83920,
            88525
        ),

        HomeworkSentence(
            "Sentence 15",
            "Mary didn't like to poop in this dirty toilet.",
            89380,
            94900
        ),

        HomeworkSentence(
            "Sentence 16",
            "He needs to pee, he drank a lot.",
            95620,
            100040
        )
    )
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

/*
 * Additional PRACTICE-ONLY variants from Lesson 10.
 *
 * Only vocabulary / grammar already available by Lesson 10
 * is used. Homework remains unchanged.
 */
object Lesson10PracticeExtraData {

    val sentences = arrayOf(

        // ========================================================
        // 1. YOU + verbs
        // ========================================================

        SpokenHomeworkSentence(
            "Você come.",
            "You eat."
        ),

        SpokenHomeworkSentence(
            "Você gosta.",
            "You like."
        ),

        SpokenHomeworkSentence(
            "Você estuda.",
            "You study."
        ),

        SpokenHomeworkSentence(
            "Você fala.",
            "You speak."
        ),

        SpokenHomeworkSentence(
            "Você quer.",
            "You want."
        ),

        SpokenHomeworkSentence(
            "Você trabalha.",
            "You work."
        ),

        SpokenHomeworkSentence(
            "Você tem.",
            "You have."
        ),

        SpokenHomeworkSentence(
            "Você vai.",
            "You go."
        ),

        SpokenHomeworkSentence(
            "Você vem.",
            "You come."
        ),

        SpokenHomeworkSentence(
            "Você escreve.",
            "You write."
        ),

        SpokenHomeworkSentence(
            "Você lê.",
            "You read."
        ),

        SpokenHomeworkSentence(
            "Você termina.",
            "You finish."
        ),

        SpokenHomeworkSentence(
            "Você abre.",
            "You open."
        ),

        SpokenHomeworkSentence(
            "Você faz xixi.",
            "You pee."
        ),

        SpokenHomeworkSentence(
            "Você faz cocô.",
            "You poop."
        ),


        // ========================================================
        // 2. HE + verbs
        // ========================================================

        SpokenHomeworkSentence(
            "Ele come.",
            "He eats."
        ),

        SpokenHomeworkSentence(
            "Ele gosta.",
            "He likes."
        ),

        SpokenHomeworkSentence(
            "Ele estuda.",
            "He studies."
        ),

        SpokenHomeworkSentence(
            "Ele fala.",
            "He speaks."
        ),

        SpokenHomeworkSentence(
            "Ele quer.",
            "He wants."
        ),

        SpokenHomeworkSentence(
            "Ele trabalha.",
            "He works."
        ),

        SpokenHomeworkSentence(
            "Ele tem.",
            "He has."
        ),

        SpokenHomeworkSentence(
            "Ele vai.",
            "He goes."
        ),

        SpokenHomeworkSentence(
            "Ele vem.",
            "He comes."
        ),

        SpokenHomeworkSentence(
            "Ele escreve.",
            "He writes."
        ),

        SpokenHomeworkSentence(
            "Ele lê.",
            "He reads."
        ),

        SpokenHomeworkSentence(
            "Ele começa.",
            "He starts."
        ),

        SpokenHomeworkSentence(
            "Ele termina.",
            "He finishes."
        ),

        SpokenHomeworkSentence(
            "Ele abre.",
            "He opens."
        ),

        SpokenHomeworkSentence(
            "Ele faz xixi.",
            "He pees."
        ),

        SpokenHomeworkSentence(
            "Ele faz cocô.",
            "He poops."
        ),


        // ========================================================
        // 3. Past forms
        // ========================================================

        SpokenHomeworkSentence(
            "Eu comi.",
            "I ate."
        ),

        SpokenHomeworkSentence(
            "Eu gostei.",
            "I liked."
        ),

        SpokenHomeworkSentence(
            "Eu estudei.",
            "I studied."
        ),

        SpokenHomeworkSentence(
            "Eu falei.",
            "I spoke."
        ),

        SpokenHomeworkSentence(
            "Eu quis.",
            "I wanted."
        ),

        SpokenHomeworkSentence(
            "Eu trabalhei.",
            "I worked."
        ),

        SpokenHomeworkSentence(
            "Eu tinha.",
            "I had."
        ),

        SpokenHomeworkSentence(
            "Eu fui.",
            "I went."
        ),

        SpokenHomeworkSentence(
            "Eu vim.",
            "I came."
        ),

        SpokenHomeworkSentence(
            "Eu escrevi.",
            "I wrote."
        ),

        SpokenHomeworkSentence(
            "Eu li.",
            "I read."
        ),

        SpokenHomeworkSentence(
            "Eu comecei.",
            "I started."
        ),

        SpokenHomeworkSentence(
            "Eu terminei.",
            "I finished."
        ),

        SpokenHomeworkSentence(
            "Eu fiz xixi.",
            "I peed."
        ),

        SpokenHomeworkSentence(
            "Eu fiz cocô.",
            "I pooped."
        ),


        // ========================================================
        // 4. Days of the week
        // ========================================================

        SpokenHomeworkSentence(
            "Eu trabalho na terça.",
            "I work on Tuesday."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho na quinta.",
            "I work on Thursday."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho na sexta.",
            "I work on Friday."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho no sábado.",
            "I work on Saturday."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho no domingo.",
            "I work on Sunday."
        ),


        // ========================================================
        // 5. Bathroom / restroom / toilet
        // ========================================================

        SpokenHomeworkSentence(
            "Eu preciso ir ao banheiro sem chuveiro agora.",
            "I need to go to the restroom now."
        ),

        SpokenHomeworkSentence(
            "Eu preciso ir à patente agora.",
            "I need to go to the toilet now."
        ),


        // ========================================================
        // 6. buy / need / sell
        // ========================================================

        SpokenHomeworkSentence(
            "Ele vende carros limpos.",
            "He sells clean cars."
        ),

        SpokenHomeworkSentence(
            "Eles compram carros limpos.",
            "They buy clean cars."
        ),


        // ========================================================
        // 7. bathroom questions
        // ========================================================

        SpokenHomeworkSentence(
            "Você queria ir ao banheiro?",
            "Did you want to go to the bathroom?"
        ),

        SpokenHomeworkSentence(
            "Você precisava ir ao banheiro?",
            "Did you need to go to the bathroom?"
        ),

        SpokenHomeworkSentence(
            "Você foi à loja?",
            "Did you go to the store?"
        ),


        // ========================================================
        // 8. wash
        // ========================================================

        SpokenHomeworkSentence(
            "Você lavou a comida na pia?",
            "Did you wash the food in the sink?"
        ),


        // ========================================================
        // 9. money / cash / dollars
        // ========================================================

        SpokenHomeworkSentence(
            "Quantos dólares você tinha?",
            "How many dollars did you have?"
        ),


        // ========================================================
        // 10. wash objects
        // ========================================================

        SpokenHomeworkSentence(
            "Você lavou o banheiro no sábado?",
            "Did you wash the bathroom on Saturday?"
        ),

        SpokenHomeworkSentence(
            "Você lavou a bicicleta no sábado?",
            "Did you wash the bicycle on Saturday?"
        ),


        // ========================================================
        // 11. child
        // ========================================================

        SpokenHomeworkSentence(
            "Seu filho fez xixi no banheiro sem chuveiro?",
            "Did your son pee in the restroom?"
        ),


        // ========================================================
        // 12. pee / poop + subjects
        // ========================================================

        SpokenHomeworkSentence(
            "Você faz xixi todos os dias?",
            "Do you pee every day?"
        ),

        SpokenHomeworkSentence(
            "Ele faz cocô todos os dias?",
            "Does he poop every day?"
        ),

        SpokenHomeworkSentence(
            "Ela faz xixi todos os dias?",
            "Does she pee every day?"
        ),


        // ========================================================
        // 13. toilet adjectives
        // ========================================================

        SpokenHomeworkSentence(
            "Meu amigo precisa comprar uma patente boa.",
            "My friend needs to buy a good toilet."
        ),

        SpokenHomeworkSentence(
            "Meu amigo precisa comprar uma patente bonita.",
            "My friend needs to buy a beautiful toilet."
        ),


        // ========================================================
        // 14. roommate
        // ========================================================

        SpokenHomeworkSentence(
            "Meu colega de quarto só faz xixi em banheiro limpo.",
            "My roommate only pees in a clean bathroom."
        ),

        SpokenHomeworkSentence(
            "Meu colega de quarto só faz cocô em patente limpa.",
            "My roommate only poops in a clean toilet."
        ),


        // ========================================================
        // 15. husband / wife / tense
        // ========================================================

        SpokenHomeworkSentence(
            "Eu falei com a esposa dele na terça.",
            "I spoke with his wife on Tuesday."
        ),

        SpokenHomeworkSentence(
            "Eu queria falar com o marido dela na terça.",
            "I wanted to speak with her husband on Tuesday."
        ),

        SpokenHomeworkSentence(
            "Eu quero falar com o marido dela na terça.",
            "I want to speak with her husband on Tuesday."
        ),


        // ========================================================
        // 16. demonstratives
        // ========================================================

        SpokenHomeworkSentence(
            "Aqueles dólares compram aquela casa.",
            "Those dollars buy that house."
        ),

        SpokenHomeworkSentence(
            "Este dinheiro compra aquela casa.",
            "This money buys that house."
        ),


        // ========================================================
        // 17. possessives
        // ========================================================

        SpokenHomeworkSentence(
            "Lave o carro grande dela, por favor.",
            "Wash her large car, please."
        ),

        SpokenHomeworkSentence(
            "Lave o carro grande deles, por favor.",
            "Wash their large car, please."
        ),

        SpokenHomeworkSentence(
            "Lave nosso carro grande, por favor.",
            "Wash our large car, please."
        ),


        // ========================================================
        // 18. negative / question
        // ========================================================

        SpokenHomeworkSentence(
            "Nós não compramos aquele carrinho.",
            "We didn't buy that little car."
        ),

        SpokenHomeworkSentence(
            "Vocês compraram aquele carrinho?",
            "Did you buy that little car?"
        ),


        // ========================================================
        // 19. room
        // ========================================================

        SpokenHomeworkSentence(
            "Nós dormimos no quarto.",
            "We sleep in the room."
        ),


        // ========================================================
        // 20. towel adjectives
        // ========================================================

        SpokenHomeworkSentence(
            "Precisamos de toalhas molhadas.",
            "We need wet towels."
        ),

        SpokenHomeworkSentence(
            "Precisamos de toalhas limpas.",
            "We need clean towels."
        ),

        SpokenHomeworkSentence(
            "Precisamos de toalhas sujas.",
            "We need dirty towels."
        ),


        // ========================================================
        // 21. bathroom / restroom / room
        // ========================================================

        SpokenHomeworkSentence(
            "O chefe não quer banheiros sujos na loja.",
            "The boss doesn't want dirty bathrooms in the store."
        ),

        SpokenHomeworkSentence(
            "O chefe não quer salas sujas na loja.",
            "The boss doesn't want dirty rooms in the store."
        ),


        // ========================================================
        // 23. toilet
        // ========================================================

        SpokenHomeworkSentence(
            "Merda! Ele não limpou a patente suja.",
            "Shit! He didn't clean the dirty toilet."
        )
    )
}
