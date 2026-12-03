package Kotlin.Fudamentos.Collections

fun main() {

    //Lists são filas
    // Sets Potes pois não possui posição fixa
    //map é um cardapio
    transformandoColeções()
}


fun listasImutaveis(){
    //val list: List<String> = listOf("A", "B", "C")
    //list é somente leitura, depois de declarado não aceita adicionar ou remover item
    // cada item fica na fica e é acessado por indice
    val nomes = listOf("Marcos", "Barbara", "José")
    var data = listOf<Int>(5, 61, 15, 15, 65,45) //declaração explicita
    var altura = listOf(1.80, 1.64, 1.90, 1.74)

    println(nomes)//imprime toda a lista
    println(nomes[0]) //imprime a posição selecionada

    println(data)
    println(data.first())
    println("Possui ${data.count()} datas")
    println("5 está em data ? ${5 in data}")
    println(altura[1])


}


fun listasMutaveis(){
    //aqui temo a mutabelist
    //podemos adicionar e remover intens da lista
    //É uma fila e os item são acessados por indice, na ordem que foram colocados
    val pedidos = mutableListOf<String>("Bolo", "Pudim", "Lasanha", "Pão de queijo")

    println(pedidos)
    println(pedidos.first())
    println("No indice 3 temos o ${pedidos[3]}")
    pedidos.add("Bolo de chocolate") //adiciona o item ao final da lista
    pedidos.add("Arroz")
    println(pedidos)
    pedidos.removeLast()// remove o ultimo item (remove first) remove o primeiro
    println(pedidos)

    pedidos.remove("Pudim")
    println(pedidos)
}


fun sets(){
    //Não recebe valores duplicados
    //Não tem posição fixa então não podemos buscar por indice numerico
    //ideal para guardar identificadores unicos como cpf, ids, tags etc...


    println("+============================ Setof ==========================")
    //listas leitura
    val frutas = setOf("Maçã", "Banana", "Uva", "Abacaxi", "Abacaxi")
    println(frutas)
    //println(frutas[1])  não funciona pois não tem posicão fixa


    //acessar item no set podemos usar o in ou um for para verificar se o item esta no st
    println("Banana" in frutas)
    
    for (fruta in frutas ){
        println("Item: $fruta")
    }

}

fun setMultavel(){
    val frutas = mutableSetOf("Abacaxi", "maçã", "pera", "Melancia")
    println(frutas)


    frutas.add("pera")
    frutas.add("Goiaba")
    println(frutas)
}

fun map(){
    //chave- valor (1 to "Marcos")
    //não aceita valor duplicadas
    //map é como se fosse o cardapio
    //caso precise mudar o cardapio durante o dia use p mutableMap

    val cardapio = mapOf(12 to "cupcake", "fini" to 5, 1 to "pirulito", 7 to "Bolo de cenoura")

    println(cardapio["fini"])
}

fun transformandoColeções(){
    //alguns metodos para usar em collection .filter{} - Deixa apenas os itens que atendem  a condição
    // .sortedBy{} - Organiza a lista em ordem crescente
    // .filterNotNull - Remove todos os valores nullos da lista
    val teste = listOf(1,5,6,9,8,12,35,26,71,5,6,45)
    println("Sorted: " +teste.sorted())
    println("Sorted Decrescente: " +teste.sortedDescending())
    println("Map: " + teste.map { 1 })
    println("Filter: "+teste.filter { it < 10 })
    println("Take: "+teste.take(2))
}
/*Dica de Ouro para o Back-end: Sequências (`asSequence`)

Quando o seu servidor lida com listas imensas de dados vindas de um banco e você encadeia `.filter().map().sortedBy()`, o Kotlin comum cria uma lista intermediária na memória para cada etapa[23][24].

Para otimizar o processamento em grandes volumes, usamos **.asSequence()**[24]:

```
val resultado = produtosGrandes.asSequence()
    .filter { it.ativo }
    .map { it.nome.uppercase() }
    .take(10)
    .toList() // Só processa e monta a lista de verdade aqui no final!

```

Isso faz com que cada elemento seja processado um a um em linha vertical (*lazy evaluation*), economizando muita memória e tempo de CPU no servidor[24][25]!*/