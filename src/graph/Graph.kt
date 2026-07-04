package graph

class Graph(val adjacencyList: Map<Int, List<Int>>)


class ListNode(var `val`: Int) {
    var next: ListNode? = null
}


val graph = Graph(
    mapOf(
        1 to listOf(2, 3),
        2 to listOf(4, 5),
        3 to listOf(6),
        4 to emptyList(),
        5 to emptyList(),
        6 to emptyList()
    )
)
