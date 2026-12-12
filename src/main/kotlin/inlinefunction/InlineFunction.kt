package inlinefunction



inline fun calculate(a:Int, b :Int): Int {
    return a+b
}

fun main() {
    val result = calculate(10, 20)
    println(result)
}