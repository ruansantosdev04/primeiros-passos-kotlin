fun main() {

    println("Informe o primeiro valor:")
    var n1 = readln().toInt()

    println("Informe o segundo valor:")
    var n2 = readln().toInt()

    println("Informe o terceiro valor:")
    var n3 = readln().toInt()

    println("Informe o quarto valor:")
    var n4 = readln().toInt()

    var maior : Int

    if(n1>n2&&n1>n3&&n1>n4) {
        maior = n1
    } else if(n2>n1&&n2>n3&&n2>n4) {
        maior = n2
    } else if(n3>n1&&n3>n2&&n3>n4) {
        maior = n3
    } else {
        maior = n4
    }

    println("O primeiro valor e: $n1")
    println("O último valor e: $n4")
    println("O maior valor e: $maior")

}