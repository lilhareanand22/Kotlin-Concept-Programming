package dsa.arrayHashing



fun main() {

    val strs = arrayOf(
        "eat", "tea", "tan", "ate", "nat", "bat"
    )

    val result = groupAnagrams(strs)

    println(result)
}

fun groupAnagrams(arr:Array<String>) : List<List<String>> {
    val map = mutableMapOf<String,MutableList<String>>()
    for(str in arr) {
        val key = str.toCharArray()
            .sorted()
            .joinToString()
        if(!map.containsKey(key)) {
            map[key] = mutableListOf()
        }
        map[key]!!.add(str)
    }
    return map.values.toList()
}