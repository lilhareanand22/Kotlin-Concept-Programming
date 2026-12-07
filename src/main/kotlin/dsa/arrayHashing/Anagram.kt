package dsa.arrayHashing

fun main() {

    val s = "anagram"
    val t = "nagaram"

    println(isAnagram(s, t))
}

fun isAnagram(s : String, t:String) : Boolean {
    val map = HashMap<Char, Int>()
    if(s.length != t.length) {
        return false
    }
    for(c in s) {
        map[c] = map.getOrDefault(c, 0) + 1
    }
    for(c in t) {
        if(!map.containsKey(c)) {
            return false
        }
        val count = map[c]!!
        if(count< 0) {
           return false
        }
    }
    return true
}