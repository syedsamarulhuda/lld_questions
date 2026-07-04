package design_patterns.observer.SearchViewModelObserver

interface SearchObserver {

    fun onStateChanged(state: SearchState)
}