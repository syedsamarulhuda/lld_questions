package design_patterns.observer.SearchViewModelObserver

class SearchViewModel {

    private val observers = mutableListOf<SearchObserver>()

    fun subscribe(observer: SearchObserver) {
        observers.add(observer)
    }

    fun unsubscribe(observer: SearchObserver) {
        observers.remove(observer)
    }

    fun search(query: String) {
        emitState(SearchState.Loading)
        val results =
            if (query == "android") {
                listOf(
                    "RecyclerView",
                    "ViewModel",
                    "Room"
                )
            } else {
                emptyList()
            }

        if (results.isEmpty()) {
            emitState(SearchState.Empty)
        } else {
            emitState(SearchState.Success(results))
        }
    }

    private fun emitState(state: SearchState) {
        observers.forEach { searchObserver ->
            searchObserver.onStateChanged(state)
        }
    }
}