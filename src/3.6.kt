fun main() {

    var contador = 0

    while (true) {

        println("Informe a primeira nota:")
        var nota1 = readln().toFloat()

        println("Informe a segunda nota:")
        var nota2 = readln().toFloat()

        var media = (nota1 + nota2) / 2

        if (media > 9.5) {
            println("Aprovado")
            contador = contador+1
        } else {
            println("Reprovado")
        }

        println("Calcular a média de outro aluno? S/N")

        var opcao = readln()
        when  {
            opcao.uppercase() == "S" -> continue
            opcao.uppercase() == "N" -> break
            else -> println("Programa encerrado")
        }
    }

    println("Quantidade de alunos aprovados: $contador")

}