package design_patterns.observer.SearchViewModelObserver

class EmptyState : SearchObserver {

    override fun onStateChanged(
        state: SearchState
    ) {

        when (state) {

            is SearchState.Empty -> {
                println("Show Empty View")
            }

            is SearchState.Success -> {
                println("Hide Empty View")
            }

            else -> {}
        }
    }
}