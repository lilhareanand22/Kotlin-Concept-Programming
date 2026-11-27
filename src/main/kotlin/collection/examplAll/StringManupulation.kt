package collection.examplAll

fun main() {
    val words = listOf("Racecar", "Android", "Madam", "Level", "Kotlin", "A man a plan a canal Panama")
    words.forEach { word ->
        val result = if (isPalindrome(word)) "✅ Palindrome" else "❌ Not Palindrome"
        println("\"$word\" → $result")
    }
    countVowelsAndConsonants("Hello Android Developer")

    val pairs = listOf(
        "Listen" to "Silent",
        "Android" to "Randoid",
        "Triangle" to "Integral",
        "Hello" to "World"
    )
    pairs.forEach { (s1, s2) ->
        val result = if (isAnagram(s1, s2)) "✅ Anagram" else "❌ Not Anagram"
        println("\"$s1\" & \"$s2\" → $result")
    }
    val input = "Android Developer"
    val duplicates = findDuplicates(input)
    println("Input      : $input")
    println("Duplicates :")
    duplicates
        .entries
        .sortedByDescending { it.value }
        .forEach { (char, count) ->
            println("  '$char' → $count times")
        }

    val inputs = listOf("swiss", "android", "aabbcc", "kotlin")
    inputs.forEach { word ->
        val result = firstNonRepeating(word)
        println("\"$word\" → First non-repeating: '${result ?: "None"}'")
    }
    val sentence = "the cat sat on the mat the cat sat"
    val frequency = wordFrequency(sentence)
        .entries
        .sortedByDescending { it.value }
    println("Word Frequency:")
    frequency.forEach { (word, count) ->
        println("  \"$word\" → $count")
    }
}

fun isPalindrome(str: String): Boolean {
    val cleaned = str.lowercase().filter { it.isLetterOrDigit() }
    return cleaned == cleaned.reversed()
}

fun countVowelsAndConsonants(str: String) {
    val vowels     = "aeiouAEIOU"
    val letters    = str.filter { it.isLetter() }
    val vowelCount = letters.count { it in vowels }
    val consCount  = letters.count { it !in vowels }
    println("String     : $str")
    println("Vowels     : $vowelCount")
    println("Consonants : $consCount")
}

fun isAnagram(s1: String, s2: String): Boolean {
    val clean1 = s1.lowercase().filter { it.isLetter() }.toCharArray().sorted()
    val clean2 = s2.lowercase().filter { it.isLetter() }.toCharArray().sorted()
    return clean1 == clean2
}
fun findDuplicates(str: String): Map<Char, Int> {
    return str.lowercase()
        .filter { it.isLetter() }
        .groupBy { it }
        .mapValues { (_, chars) -> chars.count() }
        .filter { (_, count) -> count > 1 }
}

fun firstNonRepeating(str: String): Char? {
    return str.lowercase()
        .groupBy { it }
        .entries
        .firstOrNull { (_, chars) -> chars.size == 1 }
        ?.key
}

fun wordFrequency(sentence: String): Map<String, Int> {
    return sentence
        .lowercase()
        .split(" ")
        .filter { it.isNotBlank() }
        .groupBy { it }
        .mapValues { (_, words) -> words.size }
}