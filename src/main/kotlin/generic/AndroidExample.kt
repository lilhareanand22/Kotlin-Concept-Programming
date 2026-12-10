package generic


data class ApiResponse<T> (
    val success:Boolean,
    val data:T?,
    val message:String?
)

data class User(
    val id:Int,
    val name: String
)

data class Product(
    val id:Int,
    val title:String
)

fun main() {
    val userResponse = ApiResponse(
        success = true,
        data = User(1, "Anand"),
        message = "User fetched successfully"
    )

    val productResponse = ApiResponse(
        success = true,
        data = Product(101, "Laptop"),
        message = "Product fetched successfully"
    )
    println(userResponse.data?.name)
    println(productResponse.data?.title)
}