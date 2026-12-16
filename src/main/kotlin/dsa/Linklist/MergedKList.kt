package dsa.Linklist

import java.util.PriorityQueue


fun mergeKLists(lists: Array<ListNode?>): ListNode? {

    // Min Heap: smallest node comes first
    val minHeap = PriorityQueue<ListNode>(
        compareBy { it.value }
    )

    // Step 1: Add the head of every non-empty list
    for (node in lists) {
        if (node != null) {
            minHeap.add(node)
        }
    }

    // Dummy node to build the result
    val dummy = ListNode(0)
    var current = dummy

    // Step 2: Process nodes until heap is empty
    while (minHeap.isNotEmpty()) {

        // Get the smallest node
        val smallest = minHeap.poll()

        // Attach it to the merged list
        current.next = smallest
        current = current.next!!

        // Add the next node from the same list
        if (smallest.next != null) {
            minHeap.add(smallest.next!!)
        }
    }

    return dummy.next
}