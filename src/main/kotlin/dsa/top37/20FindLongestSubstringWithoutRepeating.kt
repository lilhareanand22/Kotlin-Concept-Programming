package dsa.top37


fun main() {
    val result = longestSubstringWithoutRepeating("abcabcbb")
    println(result) // abc
}
fun longestSubstringWithoutRepeating(s: String): String {
    val seen = mutableSetOf<Char>()
    var maxLength = 0
    var left = 0
    var startIndex = 0
    for(right in s.indices) {
        while(seen.contains(s[right])) {
            seen.remove(s[left])
            left ++
        }
        seen.add(s[right])
        val windowSize = right - left + 1
        if(windowSize > maxLength) {
            maxLength = windowSize
            startIndex = left
        }
    }
    return s.substring(startIndex, startIndex + maxLength)
 }

