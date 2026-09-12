fun main() {

    // 3.8

    println("Digite um valor N:")
    var n = readln().toInt()
    while(n<1) {
        print("Digite um valor N:")
        var n1 = readln().toInt()
    }
    for(i in 1..n) {
        println("$i")
    }
}