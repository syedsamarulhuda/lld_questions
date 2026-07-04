package design_patterns.observer.SearchViewModelObserver

class ResultsList : SearchObserver {

    override fun onStateChanged(state: SearchState) {
        when (state) {
            is SearchState.Success -> {
                println("Showing results:")
                state.results.forEach {
                    println(it)
                }
            }
            else -> {}
        }
    }
}