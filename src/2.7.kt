fun main() {

    println("Leia o primeiro numero:")
    var n1 = readln().toInt()

    println("Leia o segundo numero:")
    var n2 = readln().toInt()

    println("Leia o terceiro numero:")
    var n3 = readln().toInt()

    println("Leia o quarto numero:")
    var n4 = readln().toInt()

    println("Leia o quinto numero:")
    var n5 = readln().toInt()

    println("Leia o sexto numero:")
    var n6 = readln().toInt()

    println("$n1\n$n2\n$n3\n$n4\n$n5\n$n6")

    if(n1>71) {
        n1 = 0
    }

    if(n2>71) {
        n2 = 0
    }

    if(n3>71) {
        n3 = 0
    }

    if(n4>71) {
        n4 = 0
    }

    if(n5>71) {
        n5 = 0
    }

    if(n6>71) {
        n6 = 0
    }

    var soma = n1+n2+n3+n4+n5+n6;

    println("A soma dos numeros e: $soma")
}