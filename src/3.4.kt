fun main() {

    // calcular a media dos numeros inteiros de 15 a 100

    var i = 15
    var soma = 0

    while(i<=100) {
        println("$i")
        soma = soma+i
        i++
    }

    println("$soma")

    var media: Float = soma.toFloat()/86

    println("$media")

}