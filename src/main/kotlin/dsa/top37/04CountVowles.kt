package dsa.top37

import javax.swing.tree.VariableHeightLayoutCache


fun main() {
    val result = countVowels("Hello World")
    println(result)  // Output: 3
}

fun countVowels(string: String) : Int {
//    return string.uppercase().count{
//        it in "AEIOU"
//    }
    var count = 0
    for(ch in string.uppercase()) {
        when(ch) {
            'A','E','I','O','U' -> count++
        }
    }

   return count
}
