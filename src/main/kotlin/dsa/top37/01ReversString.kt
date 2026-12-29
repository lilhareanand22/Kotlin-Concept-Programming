package dsa.top37

fun main() {
    val result = reverseString("Android")
    println(result)
}


fun reverseString(input:String):String {
    //return input.reversed()
    var reversed = StringBuilder()
    for (i in input.length - 1 downTo 0) {
        reversed.append(input[i])
    }
    return reversed.toString()
}