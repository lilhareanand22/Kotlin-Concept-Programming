package dsa.top37

fun main() {
    val result = isPalindrome("madam")
    print(result)
}

fun isPalindrome(input:String): Boolean {
    //return input == input.reversed()
    var reversed = ""
    for (i in input.length -1 downTo 0) {
        reversed += input[i]
    }
    return input == reversed
}