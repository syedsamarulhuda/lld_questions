package design_patterns.observer.SearchViewModelObserver

class LoadingSpinner : SearchObserver {

    override fun onStateChanged(state: SearchState) {
        when (state) {
            is SearchState.Loading -> {
                println("Showing  Loader ...")
            }

            is SearchState.Success,
            is SearchState.Empty -> {
                println("Hide Loader")
            }

        }
    }
}