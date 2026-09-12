fun main() {

    println("Informe o primeiro valor:")

    var n1 = readln().toInt()

    while(n1<=0||n1>10) {
        n1 = readln().toInt()
    }

    println("Informe o segundo valor:")

    var n2 = readln().toInt()

    while(n2<=0||n2>10) {
        n2 = readln().toInt()
    }

    println("Informe o terceiro valor:")

    var n3 = readln().toInt()

    while(n3<=0||n3>10) {
        n3 = readln().toInt()
    }

    println("Informe o quarto valor:")

    var n4 = readln().toInt()

    while(n4<=0||n4>10) {
        n4 = readln().toInt()
    }

    val soma = n1+n2+n3+n4

    val media = (soma)/4

    println("A media e: $media")

    if(media>5) {
        println("Você passou no teste")
    } else {
        println("Tente novamente")
    }
}