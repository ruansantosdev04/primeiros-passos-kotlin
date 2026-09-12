fun main() {

    println("Leia o primeiro numero:")
    var n1 = readln().toInt()
    println("Leia o segundo numero:")
    var n2 = readln().toInt()

    if(n1>n2) {
        println("O maior numero é: $n1")
    } else {
        println("O maior numero é: $n2")
    }

}