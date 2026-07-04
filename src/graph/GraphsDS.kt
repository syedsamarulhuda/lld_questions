import graph.Graph

fun dfs(graph: Graph, start: Int) {
    val visited = mutableSetOf<Int>()
    fun dfsRecursive(node: Int) {
        // Visit the node
        print("$node  ")

        visited.add(node)

        // Visit all the neighbors of the node that haven't been visited yet
        for (neighbor in graph.adjacencyList.getOrDefault(node, emptyList())) {
            if (!visited.contains(neighbor)) {
                dfsRecursive(neighbor)
            }
        }
    }

    // Start DFS from the start node
    dfsRecursive(start)
}

fun bfs(graph: Graph, start: Int) {
    val visited = mutableSetOf<Int>()
    val queue = ArrayDeque<Int>()

    queue.add(start)
    visited.add(start)

    while (queue.isNotEmpty()) {
        val node = queue.removeFirst()
        print("$node ")

        // Add all unvisited neighbors to the queue
        for (neighbor in graph.adjacencyList.getOrDefault(node, emptyList())) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor)
                queue.add(neighbor)
            }
        }
    }
}
