package dsa.Linklist

fun main() {
    val head = ListNode(1, ListNode(2, ListNode(3, ListNode(4, ListNode(5)))))

    print("Original list: ")
    printList(head)

    reorderList(head)

    print("Reordered list: ")
    printList(head)
}

fun reorderList(head: ListNode?) {
    if(head?.next == null) return

    //Step 1: Find middle
    var slow = head
    var fast = head

    while(fast?.next != null && fast.next?.next != null) {
        slow = slow?.next
        fast = fast.next?.next
    }
     var second = slow?.next
    slow?.next = null

    var prev:ListNode? = null
    var current = second
    while(current != null) {
        val next = current.next
        current.next = prev
        prev = current
        current = next
    }
    second = prev
    var fist = head
    while(second != null) {
        var temp1 = fist?.next
        var temp2 = second.next

        fist?.next = second
        second.next = temp1

        fist = temp1
        second = temp2
    }


}