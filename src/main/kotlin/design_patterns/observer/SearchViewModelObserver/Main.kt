package design_patterns.observer.SearchViewModelObserver

fun main() {

    val viewModel = SearchViewModel()

    val resultsList = ResultsList()
    val spinner = LoadingSpinner()
    val emptyState = EmptyState()

    // Register observers
    viewModel.subscribe(resultsList)
    viewModel.subscribe(spinner)
    viewModel.subscribe(emptyState)

    println("---- Search 1 ----")

    viewModel.search("android")

    println()

    println("---- Search 2 ----")

    viewModel.search("xyz")
}