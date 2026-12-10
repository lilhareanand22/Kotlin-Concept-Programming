package generic


fun <T> printValue(value: T) {
    println(value)
}



fun main() {
    printValue<String>("Hello Anand")
    printValue<Int>(0)
    printValue<Double>(2.00)
    printValue<Boolean>(true)


}