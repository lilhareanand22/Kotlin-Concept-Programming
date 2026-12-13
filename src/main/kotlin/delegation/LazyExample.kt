package delegation




class UserRepository {
    val userData : String by lazy {
        println("Initializing user data")
        "User data loaded successfully"
    }
}

fun main() {
   val repository = UserRepository()
   println("Object created")
   println(repository.userData)
   println(repository.userData)
}