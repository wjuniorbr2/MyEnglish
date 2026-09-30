package com.example.myenglish.data

import com.example.myenglish.R

object Lesson9BookData : BookLessonData {
    override val bookAudioResId = 0
    override val alphabetAudioResId = Lesson1BookData.ALPHABET_AUDIO_RES_ID

    override val title = BookAudioItem("LESSON 9", "", 0, 0, 0, true)
    override val verbsTitle = BookAudioItem("VERBS", "", 0, 0, 0, true)
    override val vocabularyTitle = BookAudioItem("NOUNS", "", 0, 0, 0, true)
    override val expressionsTitle = BookAudioItem("EXPRESSIONS", "", 0, 0, 0, true)
    override val grammarTitle = BookAudioItem("PERSONAL PRONOUNS", "", 0, 0, 0, true)
    override val alphabetTitle = Lesson1BookData.alphabetTitle

    override val grammarNoteText =
        "Subject: I, you, he, she, it, we, they.\n" +
        "Object: me, you, him, her, it, us, them.\n" +
        "Possessive adjective: my, your, his, her, its, our, their.\n" +
        "Possessive pronoun: mine, yours, his, hers, its, ours, theirs.\n" +
        "Reflexive: myself, yourself, himself, herself, itself, ourselves, yourselves, themselves."

    override val grammarInfoText = grammarNoteText

    override val verbs = arrayOf(
        BookAudioItem("to work - worked", "trabalhar", 0, 0, 0, true),
        BookAudioItem("to go - went - gone", "ir", 0, 0, 0, true),
        BookAudioItem("to write - wrote - written", "escrever", 0, 0, 0, true),
        BookAudioItem("to have - had - had", "ter", 0, 0, 0, true),
        BookAudioItem("to come - came - come", "vir", 0, 0, 0, true),
        BookAudioItem("to read - read - read", "ler", 0, 0, 0, true, "to read, red, red")
    )

    val nouns = arrayOf(
        BookAudioItem("bank", "banco (de dinheiro)", 0, 0, 0, true),
        BookAudioItem("boss", "chefe, patrão", 0, 0, 0, true),
        BookAudioItem("neighbor", "vizinho", 0, 0, 0, true),
        BookAudioItem("game", "jogo, brincadeira", 0, 0, 0, true),
        BookAudioItem("manager", "gerente", 0, 0, 0, true),
        BookAudioItem("parents", "pais", 0, 0, 0, true),
        BookAudioItem("name", "nome", 0, 0, 0, true),
        BookAudioItem("cat", "gato", 0, 0, 0, true),
        BookAudioItem("bicycle / bike", "bicicleta", 0, 0, 0, true),
        BookAudioItem("account", "conta", 0, 0, 0, true),
        BookAudioItem("dog", "cachorro", 0, 0, 0, true),
        BookAudioItem("time", "tempo, hora, vez", 0, 0, 0, true)
    )

    val adjectives = arrayOf(
        BookAudioItem("far (from)", "longe (de)", 0, 0, 0, true),
        BookAudioItem("near", "perto de", 0, 0, 0, true),
        BookAudioItem("close to", "perto de, próximo a", 0, 0, 0, true)
    )

    override val vocabulary = nouns

    override val expressions = arrayOf(
        BookAudioItem("last name", "sobrenome", 0, 0, 0, true),
        BookAudioItem("email account", "conta de email", 0, 0, 0, true),
        BookAudioItem("so long", "até logo", 0, 0, 0, true),
        BookAudioItem("wait a second / minute", "espera um pouquinho", 0, 0, 0, true)
    )

    override val grammarSentences = arrayOf(
        BookAudioItem("I - me - my - mine - myself", "", 0, 0, 0, true),
        BookAudioItem("You - you - your - yours - yourself", "", 0, 0, 0, true),
        BookAudioItem("He - him - his - his - himself", "", 0, 0, 0, true),
        BookAudioItem("She - her - her - hers - herself", "", 0, 0, 0, true),
        BookAudioItem("It - it - its - its - itself", "", 0, 0, 0, true),
        BookAudioItem("You (plural) - you - your - yours - yourselves", "", 0, 0, 0, true),
        BookAudioItem("We - us - our - ours - ourselves", "", 0, 0, 0, true),
        BookAudioItem("They - them - their - theirs - themselves", "", 0, 0, 0, true)
    )

    override val alphabet = Lesson1BookData.alphabet
}

object Lesson9ListeningData {

    val AUDIO_RES_ID = R.raw.lesson9_1

    val sentences = arrayOf(

        HomeworkSentence(
            "Sentence 1",
            "I didn't speak with her, she didn't wanna speak with me yesterday.",
            7220,
            13735
        ),

        HomeworkSentence(
            "Sentence 2",
            "Their friends really like small bikes.",
            14510,
            19860
        ),

        HomeworkSentence(
            "Sentence 3",
            "My idea sells more than hers.",
            20770,
            26010
        ),

        HomeworkSentence(
            "Sentence 4",
            "My neighbor needs to buy a new screen for his phone.",
            26850,
            32870
        ),

        HomeworkSentence(
            "Sentence 5",
            "What time did you sleep in your room?",
            33680,
            38415
        ),

        HomeworkSentence(
            "Sentence 6",
            "What story did you like more?",
            39130,
            44240
        ),

        HomeworkSentence(
            "Sentence 7",
            "Didn't he play football with his daughter last month?",
            45070,
            51455
        ),

        HomeworkSentence(
            "Sentence 8",
            "I need to go, so long my friend.",
            52380,
            57400
        ),

        HomeworkSentence(
            "Sentence 9",
            "I play many games but I don't play tennis.",
            58230,
            64040
        ),

        HomeworkSentence(
            "Sentence 10",
            "When does Jonathan play soccer at his house?",
            65070,
            71185
        ),

        HomeworkSentence(
            "Sentence 11",
            "I spoke with her and she prefers to go to that city.",
            72560,
            79000
        ),

        HomeworkSentence(
            "Sentence 12",
            "Did his son buy an account today?",
            80070,
            85290
        ),

        HomeworkSentence(
            "Sentence 13",
            "Did you understand the lessons yesterday?",
            86170,
            91770
        ),

        HomeworkSentence(
            "Sentence 14",
            "His dog ate the beans in the plate.",
            92650,
            98710
        ),

        HomeworkSentence(
            "Sentence 15",
            "We drank a cup of coffee when we studied French.",
            99970,
            105895
        ),

        HomeworkSentence(
            "Sentence 16",
            "He ate many apples in his house today.",
            106690,
            112405
        ),

        HomeworkSentence(
            "Sentence 17",
            "Did you open an account in the bank?",
            113300,
            118560
        ),

        HomeworkSentence(
            "Sentence 18",
            "I only play the guitar but she also plays the violin and the piano.",
            119520,
            126235
        ),

        HomeworkSentence(
            "Sentence 19",
            "She wants to drink a lot of beer at night.",
            127010,
            132885
        ),

        HomeworkSentence(
            "Sentence 20",
            "Her cheese is the good cheese in this city.",
            133770,
            138250
        )
    )
}


object Lesson9Listening2Data {

    val AUDIO_RES_ID = R.raw.lesson9_2

    val sentences = arrayOf(

        HomeworkSentence(
            "Sentence 1",
            "He went to speak with his boss last week.",
            5140,
            9760
        ),

        HomeworkSentence(
            "Sentence 2",
            "His neighbor plays this game every month.",
            10430,
            15205
        ),

        HomeworkSentence(
            "Sentence 3",
            "She worked far from her house yesterday.",
            15730,
            20520
        ),

        HomeworkSentence(
            "Sentence 4",
            "I didn't open my account in this bank, I like that bank.",
            21200,
            26700
        ),

        HomeworkSentence(
            "Sentence 5",
            "She studies near the mall with her sister.",
            27160,
            32330
        ),

        HomeworkSentence(
            "Sentence 6",
            "His parents always eat in this restaurant, they like it.",
            32980,
            38900
        ),

        HomeworkSentence(
            "Sentence 7",
            "Wait a second, I didn't finish my class.",
            39570,
            44180
        ),

        HomeworkSentence(
            "Sentence 8",
            "She came to read your book.",
            45120,
            48750
        ),

        HomeworkSentence(
            "Sentence 9",
            "Speak with him, he understands this language.",
            49750,
            54485
        ),

        HomeworkSentence(
            "Sentence 10",
            "When did they start the guitar lessons?",
            55420,
            59380
        )
    )
}


object Lesson9SpokenData {

    val sentences =
        lesson9SpokenPracticeSentences
            .map {
                SpokenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


object Lesson9WrittenData {

    val sentences =
        lesson9WrittenPracticeSentences
            .map {
                WrittenHomeworkSentence(
                    it.first,
                    it.second
                )
            }
            .toTypedArray()
}


private val lesson9SpokenPracticeSentences = arrayOf(

    "Eu trabalho longe do banco." to
        "I work far from the bank.",

    "A bicicleta dele funcionou bem ontem." to
        "His bicycle worked well yesterday.",

    "Espera aí, eu preciso falar com ela antes." to
        "Wait a second, I need to speak with her first.",

    "Ele falou com você ontem." to
        "He spoke with you yesterday.",

    "Desta vez eu quero abrir a minha conta de email." to
        "This time I want to open my email account.",

    "Eu escrevo um livro." to
        "I write a book.",

    "O gerente dele não abriu a conta no mês passado." to
        "His manager didn't open the account last month.",

    "Eu não gosto do meu sobrenome." to
        "I don't like my last name.",

    "O chefe foi pra casa." to
        "The boss went home.",

    "Eu não tenho tempo, até logo." to
        "I don't have time, so long.",

    "Você foi pra sua casa depois da aula ontem?" to
        "Did you go to your house after class yesterday?",

    "Eu li esse papel ontem, mas eu não entendi." to
        "I read this paper yesterday, but I didn't understand.",

    "O livro de história veio, você quer abri-lo?" to
        "The history book came, do you want to open it?",

    "O professor não tinha nenhum exemplo pra mim." to
        "The teacher didn't have any examples for me.",

    "Ele nunca comeu pão com ovo no café da manhã." to
        "He never ate bread with egg for breakfast.",

    "O carro dela é lindo, mas você gosta do meu?" to
        "Her car is beautiful, but do you like mine?",

    "O vizinho dele teve que trabalhar longe de casa." to
        "His neighbor had to work far from home.",

    "Meus pais só vieram para falar comigo." to
        "My parents only came to speak with me.",

    "Você entendeu o sobrenome dele?" to
        "Did you understand his last name?",

    "Ele falou, mas eu não entendi." to
        "He spoke, but I didn't understand.",

    "Você gostou da comida deles?" to
        "Did you like their food?",

    "A Maria comeu a comida dele." to
        "Maria ate his food."
)


private val lesson9WrittenPracticeSentences = arrayOf(

    "Eu trabalho perto do banco." to
        "I work near the bank.",

    "A bicicleta dele funcionou bem semana passada." to
        "His bicycle worked well last week.",

    "Espera aí, eu preciso falar com ele antes." to
        "Wait a second, I need to speak with him first.",

    "Ele tinha que falar com você ontem." to
        "He had to speak with you yesterday.",

    "Desta vez ela quer abrir a conta de email dela." to
        "This time she wants to open her email account.",

    "Eu escrevi um livro." to
        "I wrote a book.",

    "O gerente dela não abriu a conta no mês passado." to
        "Her manager didn't open the account last month.",

    "Eu não gosto do meu nome." to
        "I don't like my name.",

    "Nosso chefe foi pra casa." to
        "Our boss went home.",

    "Ele não tem tempo, até logo." to
        "He doesn't have time, so long.",

    "Ela foi pra casa dela depois da aula ontem?" to
        "Did she go to her house after class yesterday?",

    "Eu li esse livro ontem, mas eu não entendi." to
        "I read this book yesterday, but I didn't understand.",

    "O livro de história veio, você quer lê-lo?" to
        "The history book came, do you want to read it?",

    "O professor não tinha nenhum exemplo pra nós." to
        "The teacher didn't have any examples for us.",

    "Ele nunca comeu pão com ovo na janta." to
        "He never ate bread with egg for dinner.",

    "O carro dele é lindo, mas você gosta do seu?" to
        "His car is beautiful, but do you like yours?",

    "O vizinho dele teve que trabalhar longe da escola." to
        "His neighbor had to work far from school.",

    "Seus pais só vieram para falar com você." to
        "Your parents only came to speak with you.",

    "Você entendeu o sobrenome dela?" to
        "Did you understand her last name?",

    "Ela falou, mas eu não entendi." to
        "She spoke, but I didn't understand.",

    "Você gostou da comida dele?" to
        "Did you like his food?",

    "O gato grande comeu a comida dele." to
        "The big cat ate his food."
)

/*
 * Additional PRACTICE-ONLY variants from Lesson 9.
 *
 * Lesson 9 introduces subject/object pronouns and possessives,
 * so many of the source substitutions deliberately exercise
 * those forms.
 *
 * Homework remains unchanged.
 */
object Lesson9PracticeExtraData {

    val sentences = arrayOf(

        // --------------------------------------------------------
        // 1. far / near / close to
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu trabalho perto do banco.",
            "I work near the bank."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho próximo ao banco.",
            "I work close to the bank."
        ),

        SpokenHomeworkSentence(
            "Eu trabalho longe da escola.",
            "I work far from the school."
        ),


        // --------------------------------------------------------
        // 2. Time
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "A bicicleta dele funcionou bem hoje.",
            "His bicycle worked well today."
        ),


        // --------------------------------------------------------
        // 3. Object pronouns
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Espera aí, eu preciso falar com ele antes.",
            "Wait a second, I need to speak with him first."
        ),

        SpokenHomeworkSentence(
            "Espera aí, eu preciso falar com eles antes.",
            "Wait a second, I need to speak with them first."
        ),

        SpokenHomeworkSentence(
            "Espera aí, eu preciso falar com você antes.",
            "Wait a second, I need to speak with you first."
        ),


        // --------------------------------------------------------
        // 4. Speak / had to
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele falou com ela ontem.",
            "He spoke with her yesterday."
        ),

        SpokenHomeworkSentence(
            "Ele falou conosco ontem.",
            "He spoke with us yesterday."
        ),


        // --------------------------------------------------------
        // 5. Possessives
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Desta vez ele quer abrir a conta de email dele.",
            "This time he wants to open his email account."
        ),


        // --------------------------------------------------------
        // 6. Write / read
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu gostei de escrever um livro.",
            "I liked to write a book."
        ),

        SpokenHomeworkSentence(
            "Eu gosto de ler um livro.",
            "I like to read a book."
        ),


        // --------------------------------------------------------
        // 7. Manager + possessives
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Nosso gerente não abriu a conta no mês passado.",
            "Our manager didn't open the account last month."
        ),

        SpokenHomeworkSentence(
            "O gerente deles não abriu a conta no mês passado.",
            "Their manager didn't open the account last month."
        ),


        // --------------------------------------------------------
        // 8. Name / last name
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ela não gosta do sobrenome dela.",
            "She doesn't like her last name."
        ),

        SpokenHomeworkSentence(
            "Ele não gosta do sobrenome dele.",
            "He doesn't like his last name."
        ),

        SpokenHomeworkSentence(
            "Você não gosta do seu sobrenome.",
            "You don't like your last name."
        ),


        // --------------------------------------------------------
        // 9. Boss / manager
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O chefe dele foi pra casa.",
            "His boss went home."
        ),

        SpokenHomeworkSentence(
            "O gerente foi pra casa.",
            "The manager went home."
        ),


        // --------------------------------------------------------
        // 10. Have time
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Nós não temos tempo, até logo.",
            "We don't have time, so long."
        ),


        // --------------------------------------------------------
        // 11. Possessive adjectives
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele foi pra casa dele depois da aula ontem?",
            "Did he go to his house after class yesterday?"
        ),

        SpokenHomeworkSentence(
            "Eles foram pra casa deles depois da aula ontem?",
            "Did they go to their house after class yesterday?"
        ),


        // --------------------------------------------------------
        // 12. Read
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Eu li esse livro ontem, mas eu não entendi.",
            "I read this book yesterday, but I didn't understand."
        ),


        // --------------------------------------------------------
        // 13. Object IT
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O livro de história veio, você quer lê-lo?",
            "The history book came, do you want to read it?"
        ),

        SpokenHomeworkSentence(
            "O livro de história veio, você quer comprá-lo?",
            "The history book came, do you want to buy it?"
        ),


        // --------------------------------------------------------
        // 14. me / us / him
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O professor não tinha nenhum exemplo pra nós.",
            "The teacher didn't have any examples for us."
        ),

        SpokenHomeworkSentence(
            "O professor não tinha nenhum exemplo pra ele.",
            "The teacher didn't have any examples for him."
        ),


        // --------------------------------------------------------
        // 15. Meals
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ele nunca comeu pão com ovo na janta.",
            "He never ate bread with egg for dinner."
        ),

        SpokenHomeworkSentence(
            "Ele nunca comeu pão com ovo no almoço.",
            "He never ate bread with egg for lunch."
        ),


        // --------------------------------------------------------
        // 16. Possessive pronouns
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O carro dele é lindo, mas você gosta do seu?",
            "His car is beautiful, but do you like yours?"
        ),

        SpokenHomeworkSentence(
            "O seu carro é lindo, mas você gosta do nosso?",
            "Your car is beautiful, but do you like ours?"
        ),


        // --------------------------------------------------------
        // 17. Far from
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O vizinho dele teve que trabalhar longe do banco.",
            "His neighbor had to work far from the bank."
        ),


        // --------------------------------------------------------
        // 18. Parents + pronouns
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Os pais dele só vieram para falar com ele.",
            "His parents only came to speak with him."
        ),

        SpokenHomeworkSentence(
            "Os pais dela só vieram para falar com ela.",
            "Her parents only came to speak with her."
        ),


        // --------------------------------------------------------
        // 19. Last name
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Você entendeu o sobrenome deles?",
            "Did you understand their last name?"
        ),


        // --------------------------------------------------------
        // 20. Subject pronouns
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Ela falou, mas eu não entendi.",
            "She spoke, but I didn't understand."
        ),

        SpokenHomeworkSentence(
            "Eles falaram, mas eu não entendi.",
            "They spoke, but I didn't understand."
        ),


        // --------------------------------------------------------
        // 21. Possessive adjectives
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "Você gostou da comida dele?",
            "Did you like his food?"
        ),

        SpokenHomeworkSentence(
            "Você gostou da comida dela?",
            "Did you like her food?"
        ),


        // --------------------------------------------------------
        // 22. Cat / dog
        // --------------------------------------------------------

        SpokenHomeworkSentence(
            "O cachorro pequeno comeu a comida dele.",
            "The small dog ate his food."
        )
    )
}
