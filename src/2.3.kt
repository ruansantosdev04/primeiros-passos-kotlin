fun main() {

    println("Leia o primeiro numero:")
    var n1 = readln().toInt()
    println("Leia o segundo numero:")
    var n2 = readln().toInt()
    println("Leia o terceiro numero:")
    var n3 = readln().toInt()

    if(n1>n2&&n1>n3) {
        println("O maior numero é: $n1")
    } else if(n2>n1&&n2>n3) {
        println("O maior numero é: $n2")
    } else {
        println("O maior numero é: $n3")
    }

}