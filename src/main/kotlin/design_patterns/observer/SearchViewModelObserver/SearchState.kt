package design_patterns.observer.SearchViewModelObserver

sealed class SearchState {

    object Loading : SearchState()

    data class Success(
        val results: List<String>
    ) : SearchState()

    object Empty : SearchState()
}