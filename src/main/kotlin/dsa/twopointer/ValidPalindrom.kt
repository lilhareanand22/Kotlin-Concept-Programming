package dsa.twopointer



fun main() {
    val palindrome = "A man, a plan, a canal: Panama"
    val notPalindrome = "race a car"

    println("Is \"$palindrome\" a palindrome? ${isPalindrome(palindrome)}")
    println("Is \"$notPalindrome\" a palindrome? ${isPalindrome(notPalindrome)}")
}


internal fun isPalindrome(s: String): Boolean {
   var left = 0
   var right = s.length - 1
   while(left < right) {
       while(left< right && !s[left].isLetterOrDigit()) {
           left++
       }
       while(left< right && !s[right].isLetterOrDigit()) {
           right--
       }
      if(s[left].lowercaseChar() != s[right].lowercaseChar()) {
          return false
      }
     left++
     right--

   }
    return true
}
