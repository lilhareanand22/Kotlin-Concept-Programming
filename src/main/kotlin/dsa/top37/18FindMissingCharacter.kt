package dsa.top37


fun main() {
    val result = findMissingCharacter("thequickbrownfoxjumpoverlazydog")
    println(result)
}

fun findMissingCharacter(input: String): Char? {
    val fullAlphabet = "abcdefghijklmnopqrstuvwxyz"
    for(char in fullAlphabet) {
        if (char !in input) return char
    }
    return  null
}

