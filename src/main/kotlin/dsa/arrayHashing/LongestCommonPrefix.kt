package dsa.arrayHashing



fun main() {
    val words = arrayOf("flower", "flow", "flight")
    println(longestCommonPrefix(words))
}

fun longestCommonPrefix(strs: Array<String>): String {
    if(strs.isEmpty()) return ""
    var prefix = strs[0]
    for(i in 1 until strs.size) {
        while(!strs[i].startsWith(prefix)) {
            prefix = prefix.substring(0, prefix.length - 1)
            if(prefix.equals("")) {
                return ""
            }
        }
    }
    return prefix
}