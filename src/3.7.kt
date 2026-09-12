fun main() {
    // 3.7

     var soma: Double = 0.0

    for (i in 1..6) {
        var leitura = 0
        println("Digite a $i° nota: ")
        leitura = readln().toInt()
        while(leitura !in 0..10) {
            println("Digite a $i° nota novamente")
            leitura = readln().toInt()
        }
        soma = soma+leitura
    }

    print("A média das notas é: ${soma/6}")

}