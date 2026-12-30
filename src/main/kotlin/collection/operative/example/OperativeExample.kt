package collection.operative.example


fun main() {
    val list = mutableListOf("a", "b", "c", "d")

    list.add(1, "z")               // [a, z, b, c, d]   insert at a position
    list[0] = "A"                  // [A, z, b, c, d]   replace
    list.remove("z")               // [A, b, c, d]      remove by value
    list.removeAt(0)               // [b, c, d]         remove by position
    list.removeAll { it == "c" }   // [b, d]            remove every match
    list.addAll(listOf("e", "f"))  // [b, d, e, f]
    list.retainAll { it != "d" }   // [b, e, f]         keep only matches
    list.clear()                   // []


    //MutableMap
    val stock = mutableMapOf("tea" to 5)

    stock["milk"] = 2                         // add or replace
    println(stock["sugar"])                   // null
    println(stock.getOrDefault("sugar", 0))   // 0   doesn't store anything
    println(stock.getOrPut("sugar") { 9 })    // 9   stores it, then returns it
    stock.merge("tea", 3, Int::plus)          // tea: 5 + 3 = 8  (JVM only)
    stock.remove("milk")
    println(stock) // {tea=8, sugar=9}

    //ArrayDeque
    val queue = ArrayDeque(listOf(1, 2, 3))
    queue.addFirst(0)
    queue.addLast(4)
    println(queue.removeFirst())   // 0
    println(queue.removeLast())    // 4
    println(queue) // [1, 2, 3]

    val n = mutableListOf(3, 1, 2)
    n.remove(1)
    println(n)
    n.removeAt(1)
    println(n)
}