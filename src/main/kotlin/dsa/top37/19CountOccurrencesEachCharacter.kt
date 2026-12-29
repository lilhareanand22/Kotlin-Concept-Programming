package dsa.top37


fun main() {
    val result = countCharacterOccurrences("hello")
    println(result)
}
fun countCharacterOccurrences(string:String) : Map<Char, Int> {
    //return string.groupingBy { it }.eachCount()
    val map = HashMap<Char, Int>()
    for (num in string) {
        map[num] = map.getOrDefault(num, 0) + 1
    }

    return map
}
