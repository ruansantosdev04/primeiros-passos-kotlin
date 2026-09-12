import kotlin.compareTo
fun main() {

    var continuar = true

    while(continuar==true) {

        println("Digite um numero:")

        var n1 = readln().toInt()

        if (n1 > 0) {
            println("O numero é positivo")
        } else if (n1 < 0) {
            println("O numero é negativo")
        } else {
            println("O numero é zero")
        }

        println("Deseja continuar o programa? S/N")
        var resposta = readln().uppercase()
        if(resposta=="S") {
            continuar = true
        } else if(resposta=="N") {
            continuar = false
        }
    }
}