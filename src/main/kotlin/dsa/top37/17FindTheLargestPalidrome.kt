package dsa.top37


fun main() {
    val result = largestPalindrome("babad")
    println(result)
}

fun largestPalindrome(string: String) : String{

    var largestSubstring = ""
    for (i in string.indices) {
        for(j in i +1 ..string.length) {
            val substring = string.substring(i,j)
            if(substring == substring.reversed() && substring.length > largestSubstring.length) {
                largestSubstring = substring
            }
        }
    }
   return largestSubstring
}
