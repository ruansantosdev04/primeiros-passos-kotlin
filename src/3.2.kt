fun main() {

    println("Digite o primeiro valor:")
    var n1 = readln().toInt()

    println("Digite o segundo valor:")
    var n2 = readln().toInt()

    while(n2<=0) {

        n2 = readln().toInt()

    }

    var divisao: Float = n1.toFloat()/n2.toFloat()

    println("$divisao")

}