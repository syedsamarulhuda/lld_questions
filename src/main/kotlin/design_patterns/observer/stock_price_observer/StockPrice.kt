package design_patterns.observer.stock_price_observer

data class StockPrice(
    val symbol: String,
    val price: Double,
    val change: Double,
    val timestamp: Long
)