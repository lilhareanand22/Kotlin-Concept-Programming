package dsa.Linklist

fun main() {
    // Input lists: 1 -> 3 -> 5 and 2 -> 4 -> 6
    val list1 = ListNode(1, ListNode(3, ListNode(5)))
    val list2 = ListNode(2, ListNode(4, ListNode(6)))

    val mergedList = mergeTwoListsNode(list1, list2)

    var current = mergedList
    val values = mutableListOf<Int>()

    while (current != null) {
        values += current.value
        current = current.next
    }

    println("Merged list: ${values.joinToString(" -> ")}")
}

fun mergeTwoListsNode(list1: ListNode?, list2: ListNode?) : ListNode?{
    val dummy = ListNode(0)
    var current: ListNode? = dummy
    var l1 = list1
    var l2 = list2
    while(l1 != null && l2 != null) {
        if(l1.value <= l2.value) {
            current?.next = l1
            l1 = l1.next
        } else {
            current?.next = l2
            l2 = l2.next
        }
        current = current?.next
    }

    current?.next = l1?:l2
    return dummy.next
}
