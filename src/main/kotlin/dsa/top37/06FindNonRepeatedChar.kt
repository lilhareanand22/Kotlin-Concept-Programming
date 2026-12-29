package dsa.top37

fun main() {
    val result = firstNonRepeatedCharacter("swiss")
    println(result)
}

fun firstNonRepeatedCharacter(string:String): ArrayList<Char> {
    var charReq = HashMap<Char, Int>()
    var arrlist = ArrayList<Char>()
    for(ch in string) {
        charReq[ch] = charReq.getOrDefault(ch,  0) + 1
    }
    for (ch in string) {
        if(charReq[ch] == 1) {
            arrlist.add(ch)
        }
    }
  return arrlist
}