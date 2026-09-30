package com.example.myenglish.data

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

object Lesson9SpokenData {
    val sentences = lesson9PracticeSentences.map {
        SpokenHomeworkSentence(it.first, it.second)
    }.toTypedArray()
}

object Lesson9WrittenData {
    val sentences = lesson9PracticeSentences.map {
        WrittenHomeworkSentence(it.first, it.second)
    }.toTypedArray()
}

private val lesson9PracticeSentences = arrayOf(
    "Eu trabalho longe do banco." to "I work far from the bank.",
    "A bicicleta dele funcionou bem ontem." to "His bicycle worked well yesterday.",
    "Espera aí, eu preciso falar com ela antes." to "Wait a second, I need to speak with her first.",
    "Ele falou com você ontem." to "He spoke with you yesterday.",
    "Desta vez eu quero abrir a minha conta de email." to "This time I want to open my email account.",
    "Eu escrevo um livro." to "I write a book.",
    "O gerente dele não abriu a conta no mês passado." to "His manager didn't open the account last month.",
    "Eu não gosto do meu sobrenome." to "I don't like my last name.",
    "O chefe foi pra casa." to "The boss went home.",
    "Eu não tenho tempo, até logo." to "I don't have time, so long.",
    "Você foi pra sua casa depois da aula ontem?" to "Did you go to your house after class yesterday?",
    "Eu li esse papel ontem, mas eu não entendi." to "I read this paper yesterday, but I didn't understand.",
    "O livro de história veio, você quer abri-lo?" to "The history book came, do you want to open it?",
    "O professor não tinha nenhum exemplo pra mim." to "The teacher didn't have any examples for me.",
    "Ele nunca comeu pão com ovo no café da manhã." to "He never ate bread with egg for breakfast.",
    "O carro dela é lindo, mas você gosta do meu?" to "Her car is beautiful, but do you like mine?",
    "O vizinho dele teve que trabalhar longe de casa." to "His neighbor had to work far from home.",
    "Meus pais só vieram para falar comigo." to "My parents only came to speak with me.",
    "Você entendeu o sobrenome dele?" to "Did you understand his last name?",
    "Ele falou, mas eu não entendi." to "He spoke, but I didn't understand.",
    "Você gostou da comida deles?" to "Did you like their food?",
    "A Maria comeu a comida dele." to "Maria ate his food."
)