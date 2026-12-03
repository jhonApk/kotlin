package Kotlin.Fudamentos.Repetição

fun main() {

}

fun testeDoWhile(){
    var count = 0

    do {
        println("Começando a contagem: ") //executa a contagem pelo menos uma vez
        println(count)
        count++
    }while (count >= 10) //apos verifica se essa condição é verdadeira continua executando
}

