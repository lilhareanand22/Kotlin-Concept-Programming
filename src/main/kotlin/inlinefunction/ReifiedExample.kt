package inlinefunction




inline fun <reified T> printType() {
    println(T::class.simpleName)
}

fun main() {
    printType<String>()
    printType<Int>()
}
