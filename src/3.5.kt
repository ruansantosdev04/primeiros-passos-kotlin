fun main() {

    var soma = 0

    // Leia dois inteiros (sendo o primeiro menor que o segundo) e calcule a média desses números e de todos os inteiros entre eles.

    println("Digite o primeiro valor:")
    var n1 = readln().toInt()

    println("Digite o segundo valor:")
    var n2 = readln().toInt()

    while(n1>n2) {
        n1 = readln().toInt()
    }

    var denomidador = n2-n1

    // calculando e mostrando media de n1 e n2

    val mediaN1N2: Float = (n1.toFloat()+n2.toFloat())/2

    println("$mediaN1N2")

    var i = n1


}