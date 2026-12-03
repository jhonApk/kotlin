package Kotlin.Fudamentos.NullSafety

fun main() {
    elvisOperator2()
}

fun elvisOperator(){
    val usuario: String? = null

    val nomeExibido: String = usuario ?: "Usuario desconecido"

    println(nomeExibido)

}

fun elvisOperator2(){
    val usuario: String? = "Marcos"

    val tamnhoNome = usuario?.length ?: "Tamanho nullo"

    println(tamnhoNome)

}


fun testeElvis(){
    val idade = 19
    val isAproved = "Entrada Liberada"
    val notAproved = "Entrada não autorizada"


    if (idade >= 18){
        
    }
}
