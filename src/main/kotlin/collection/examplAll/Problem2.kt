package collection.examplAll

//Problem: Given a list of employees, find the highest paid employee in each department and print them sorted by salary descending.
fun main() {
    val employees = listOf(
        Employee(1, "Varsha",  "Android", 120000.0),
        Employee(2, "Ravi",    "Android",  95000.0),
        Employee(3, "Sneha",   "Backend", 130000.0),
        Employee(4, "Arjun",   "Backend",  85000.0),
        Employee(5, "Meena",   "Design",   90000.0),
        Employee(6, "Kiran",   "Design",   75000.0)
    )
    val result = employees
        .groupBy { it.department }
        .mapValues { (_, emps) ->
            emps.maxByOrNull { it.salary }                     // best paid in each
        }
        .mapNotNull { (dept, emp) ->
            emp?.let { dept to it }                            // skip nulls safely
        }
        .sortedByDescending { (_, emp) -> emp.salary }

    println("🏆 Top Earner Per Department:")
    result.forEach { (dept, emp) ->
        println("  $dept → ${emp?.name} (₹${emp?.salary})")
    }
}

data class Employee(
    val id: Int,
    val name: String,
    val department: String,
    val salary: Double
)