package collection.operative.example


fun main() {
    val players = listOf(
        Player("Asha", 90, 45),
        Player("Ravi", 95, 50),
        Player("Meera", 90, 40),
        Player("John", 70, 30)
    )
    val nums = listOf(5, 3, 8, 1)
    println(nums.sorted())
    println(nums.sortedDescending())
    println(nums.reversed())
    println(players.sortedBy { it.score }.map { it.name })
    println(players.sortedByDescending { it.score }.map { it.name })

    val leaderboard = players.sortedWith(
        compareByDescending<Player> { it.score }   // highest score first
            .thenBy { it.time }                    // tie: lowest time first
    ).map { it.name }
    println(leaderboard)
    val list = listOf("kiwi", "fig", "apple", "plum")
    val lengthFinding = list.sortedWith (
        compareBy<String> {it.length}.thenBy { it }
    )
    println(lengthFinding)
    val sentence = "to be or not to be to"

    val result = sentence
        .split(" ")
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(2)

    println(result)
}

data class Player(val name: String, val score: Int, val time: Int)