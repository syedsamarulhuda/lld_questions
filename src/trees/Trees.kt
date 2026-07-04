package trees

fun isValidBST(root: TreeNode?): Boolean {

    if (root?.left == null && root?.right == null) {
        return true
    }

    if (root.left?.`val`!! > root.right?.`val`!!)
        return true

    return isValidBST(root.left) && isValidBST(root.right)

}

fun depthOfTree(root: TreeNode?): Int {

    if (root == null) {
        return 0
    }
    val leftHeight = depthOfTree(root?.left)
    val rightHeight = depthOfTree(root?.right)

    return Math.max(leftHeight, rightHeight) + 1
}

fun isSumTree(root: TreeNode?): Boolean {
    if (root == null || (root.left == null && root.right == null)) {
        return true
    }
    val ls = sum(root.left)
    val rs = sum(root.right)

    return (root.`val`==ls+rs) && isSumTree(root.left) && isSumTree(root.right)

}

fun sum(root: TreeNode?):Int{
    if(root==null)
    {
        return 0
    }
    return sum(root.left)+root.`val`+ sum(root.right)
}


fun buildTree(preorder: IntArray, inorder: IntArray): TreeNode? {
    if (preorder.isEmpty() || inorder.isEmpty()) {
        return null
    }

    val rootValue = preorder[0]
    val root = TreeNode(rootValue)

    val inorderIndex = inorder.indexOf(rootValue)

    // Recursively build left and right subtrees
    root.left = buildTree(
        preorder.sliceArray(1..inorderIndex),
        inorder.sliceArray(0 until inorderIndex)
    )
    root.right = buildTree(
        preorder.sliceArray(inorderIndex + 1 until preorder.size),
        inorder.sliceArray(inorderIndex + 1 until inorder.size)
    )

    return root
}

fun buildTree2(inorder: IntArray, postorder: IntArray): TreeNode? {
    if (inorder.isEmpty() || postorder.isEmpty()) return null

    val rootValue = postorder.last()
    val root = TreeNode(rootValue)

    val rootIndex = inorder.indexOf(rootValue)

    root.right = buildTree2(
        inorder.copyOfRange(rootIndex + 1, inorder.size),
        postorder.copyOfRange(0, postorder.size - 1)
    )
    root.left = buildTree2(
        inorder.copyOfRange(0, rootIndex),
        postorder.copyOfRange(0, postorder.size - (inorder.size - rootIndex))
    )

    return root
}

fun flatten(root: TreeNode?) {
    var current = root

    while (current != null) {
        // If the current node has a left child
        if (current.left != null) {
            // Find the rightmost node of the left subtree
            var rightMost = current.left
            while (rightMost?.right != null) {
                rightMost = rightMost.right
            }
            // Connect the rightmost node's right to the current node's right
            rightMost?.right = current.right
            // Move the left subtree to the right
            current.right = current.left
            current.left = null
        }
        // Move to the next node
        current = current.right
    }
}