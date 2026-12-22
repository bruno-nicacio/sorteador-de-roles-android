package com.exemplo.sorteador

data class Role(val nome: String, val categoria: String)

val roles = listOf(
    Role("Cozinhar uma receita que você nunca fez", "casa"),
    Role("Maratonar três episódios de uma série nova", "casa"),
    Role("Organizar aquela gaveta bagunçada", "casa"),
    Role("Aprender um truque de cartas", "casa"),
    Role("Caminhar por um bairro que você pouco conhece", "rua"),
    Role("Ver o pôr do sol em algum lugar aberto", "rua"),
    Role("Tomar um sorvete de um sabor diferente", "rua"),
    Role("Tirar cinco fotos de coisas amarelas", "rua"),
    Role("Mandar mensagem para um amigo sumido", "social"),
    Role("Chamar alguém para um jogo de tabuleiro", "social"),
    Role("Ligar para um parente só para conversar", "social"),
)

/** Sorteia um rolê da categoria, evitando repetir o anterior. */
fun sortear(categoria: String?, anterior: Role?): Role {
    val opcoes = roles.filter { categoria == null || it.categoria == categoria }
    return opcoes.filter { it != anterior }.random()
}

