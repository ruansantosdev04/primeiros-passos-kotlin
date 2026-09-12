fun main() {

    println("Leia o primeiro numero:")
    var n1 = readln().toInt()

    println("Leia o segundo numero:")
    var n2 = readln().toInt()

    println("Leia o terceiro numero:")
    var n3 = readln().toInt()

    var maiorNumero: Int
    var segundoMaior: Int
    var soma: Int

    // Descobre o maior
    if (n1 > n2 && n1 > n3) {
        maiorNumero = n1

        if (n2 > n3) {
            segundoMaior = n2
        } else {
            segundoMaior = n3
        }

    } else if (n2 > n1 && n2 > n3) {
        maiorNumero = n2

        if (n1 > n3) {
            segundoMaior = n1
        } else {
            segundoMaior = n3
        }

    } else {
        maiorNumero = n3

        if (n1 > n2) {
            segundoMaior = n1
        } else {
            segundoMaior = n2
        }
    }

    soma = maiorNumero + segundoMaior

    println("Maior número: $maiorNumero")
    println("Segundo maior: $segundoMaior")
    println("Soma dos dois maiores: $soma")
}