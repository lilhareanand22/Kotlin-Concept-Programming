package dsa.arrayHashing



fun main() {
    val codec = Codec()
    val words = listOf("hello", "world", "", "kotlin#rocks")

    val encoded = codec.encode(words)
    val decoded = codec.decode(encoded)

    println("Original: $words")
    println("Encoded: $encoded")
    println("Decoded: $decoded")
}

class Codec {

    fun encode(strs: List<String>) : String{
        val result = StringBuilder()
        for(str in strs){
            result.append(str.length)
            result.append("#")
            result.append(str)
        }
       return result.toString()
    }

    fun decode(strs:String) : List<String> {
        val result = mutableListOf<String>()
        var i =  0
        while(i < strs.length) {
            var j = i
            while(strs[j] != '#') {
                j++
            }

            val length = strs.substring(i,j).toInt()
            j++
            val str = strs.substring(j, j + length)
            result.add(str)
            i = j + length
        }
       return result
    }

}