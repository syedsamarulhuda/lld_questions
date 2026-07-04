package design_patterns.observer.stock_price_observer

interface StockObserver {

   fun onStockChange(state: StockState)
}