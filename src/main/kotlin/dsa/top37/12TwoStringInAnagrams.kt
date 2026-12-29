package dsa.top37


fun main() {
    val result = areAnagrams("listen", "silent")
    println(result)
}

fun areAnagrams(s1: String,  s2:String) : Boolean {
    return s1.toCharArray().sorted() == s2.toCharArray().sorted()
}