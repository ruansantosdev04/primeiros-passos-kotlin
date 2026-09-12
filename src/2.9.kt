import java.time.LocalDate

fun main() {

    println("Informe o ano de nascimento:")
    var anoNascimento = readln().toInt()

    var anoAtual = LocalDate.now().year

    if(anoAtual-anoNascimento>=16) {
        println("Você pode votar esse ano")
    } else {
        println("Você não pode votar esse ano")
    }
}