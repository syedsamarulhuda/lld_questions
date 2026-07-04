package design_patterns.observer.stock_price_observer

sealed class StockState {

    object Loading : StockState()

    data class Updated(
        val stock: StockPrice
    ) : StockState()

    data class Error(
        val message: String
    ) : StockState()
}