package Kotlin.Exercicios

fun main () {
    val usuarioComum = setOf("PRODUTO_VISUALIZAR", "CARRINHO_ADICIONAR")
    val usuarioAdmin = setOf("PRODUTO_VISUALIZAR", "PRODUTO_DELETAR", "RELATORIO_EXPORTAR")
    println(temPermissaoDeletar(usuarioComum)) // Deve imprimir: false println(temPermissaoDeletar(usuarioAdmin)) // Deve imprimir: true
    println(temPermissaoDeletar(usuarioAdmin)) // Deve imprimir: false println(temPermissaoDeletar(usuarioAdmin)) // Deve imprimir: true

    println("=================================  Exercicio 2 =============================")
    FiltroDuplicdas()
}


fun temPermissaoDeletar(permissoes: Set<String>): Boolean{
    return "PRODUTO_DELETAR" in permissoes
}


fun FiltroDuplicdas() {
    val transacoesBrutas = listOf("TX-101", "TX-102", "TX-101", "TX-103", "TX-102", "TX-104") // TODO: Converta 'transacoesBrutas' para um Set de elementos únicos
    val transacoesUnicas: Set<String> = transacoesBrutas.toSet()


    println("Total de transações únicas: ${transacoesUnicas.size}") // Deve imprimir 4
}