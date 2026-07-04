package design_patterns.observer.stock_price_observer

class StockScreen {

    fun render(stockPrice: StockPrice){
        println("Stock Price: ${stockPrice.symbol} ${stockPrice.price}")
        println("Stock Price Changes: ${stockPrice.change}")
        println("Stock Time Stamp: ${stockPrice.timestamp}")

    }
}