package generic


fun <T> printValue(value: T) {
    println(value)
}



fun main() {
    printValue("Hello Anand")
    printValue(0)
    printValue(2.00)
    printValue(true)


}