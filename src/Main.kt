import trees.TreeNode
import trees.flatten
import trees.isSumTree

fun main() {

    /*  val head1 = ListNode(1)
      head1.next = ListNode(2)
      head1.next?.next = ListNode(2)
      head1.next?.next?.next = ListNode(3)
      head1.next?.next?.next?.next = ListNode(4)*/

    /*  val head2 = ListNode(6)
      head2.next = ListNode(5)
      head2.next?.next = ListNode(9)*/

    val root = TreeNode(26)
    root.left = TreeNode(10)
    root.right = TreeNode(3)
    root?.right?.right = TreeNode(3)
    root.left?.left = TreeNode(4)
    root.left?.right = TreeNode(6)

    flatten(root)

    // Print the flattened tree
    var current = root
    while (current != null ) {
        print("${current.`val`} ")
        current = current.right!!
    }
}




