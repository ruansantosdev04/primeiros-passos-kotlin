fun main() {

    var dentroDoIntervalo = 0
    var foraDoIntervalo = 0

    for(i in 1..10) {
        println("Digite o $i° valor:")
        var leitura = readln().toInt()
        if(leitura>=24&&leitura<=42) {
            dentroDoIntervalo = dentroDoIntervalo+1
        } else {
            foraDoIntervalo = foraDoIntervalo+1
        }
    }

    println("A quantidade de números dentro do intervalo de 24 a 42 é: $dentroDoIntervalo")
    println("A quantidade de números dentro do intervalo de 24 a 42 é: $foraDoIntervalo")

}