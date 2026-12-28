package higherOrderFunction




fun main() {
   repeatTask(3)  {
       index -> println("Number $index square: ${index * index}")
   }
   loadUser(5){name -> println(name)}
   loadUser(-1, onError = {println(it)}) { name -> println(name)}
}


fun repeatTask(times: Int, action: (Int) -> Unit) {
    for (i in 0 until times) {
        action(i)
    }
}

fun loadUser(
    id:Int,
    onError: ((String) -> Unit)? = null,
    onLoading: () -> Unit = {},
    onSuccess: (String) -> Unit
) {
    onLoading()
    if(id > 0) onSuccess("User $id")
    else onError?.invoke("Invalid id")
}

