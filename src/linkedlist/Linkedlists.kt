package linkedlist

fun deleteDuplicates(head: ListNode?): ListNode? {
    var first = head
    var second = head?.next

    while(first?.next!=null && second?.next!=null){
        println("##DATA first ${first?.`val`}")
        println("##DATA second ${second?.`val`}")

        second=second.next?.next
        first=first.next

    }
    return first
}

fun rotateRight(head: ListNode?, k: Int): ListNode? {
    if (head == null || head.next == null || k == 0) return head

    var length = 1
    var current = head
    while (current?.next != null) {
        current = current.next
        length++
    }

    current?.next = head
    val rotateSteps = length - (k % length)
    var newTail = head
    for (i in 1 until rotateSteps) {
        newTail = newTail?.next
    }

    val newHead = newTail?.next
    newTail?.next = null

    return newHead
}

fun swapPairs(head: ListNode?): ListNode? {
    val dummy = ListNode(0)
    dummy.next = head
    var prev = dummy

    while (prev.next != null && prev.next?.next != null) {
        val first = prev.next
        val second = prev.next?.next

        first?.next = second?.next
        second?.next = first
        prev.next = second

        prev = first!!
    }

    return dummy.next
}

fun removeNthFromEnd(head: ListNode?, n: Int): ListNode? {
    val dummy = ListNode(0) // Create a dummy node to simplify edge cases
    dummy.next = head
    var first: ListNode? = dummy
    var second: ListNode? = dummy

    for (i in 0..n) {
        first = first?.next
    }

    while (first != null) {
        first = first.next
        second = second?.next
    }

    second?.next = second?.next?.next

    return dummy.next
}

fun addTwoLinkedList(l1: ListNode?, l2: ListNode?):ListNode? {
    var p1 = l1
    var p2 = l2
    var carry = 0

    val dummyHead = ListNode(0)
    var current = dummyHead

    while (p1 != null || p2 != null || carry != 0) {

        val x = p1?.`val` ?: 0
        val y = p2?.`val` ?: 0

        val sum = x + y + carry
        carry = sum / 10

        current.next = ListNode(sum % 10)
        current = current.next!!

        p1 = p1?.next
        p2 = p2?.next
    }

    return dummyHead.next
}
