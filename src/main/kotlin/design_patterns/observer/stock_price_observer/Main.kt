package design_patterns.observer.stock_price_observer

fun main() {

    val observable = StockObservable()
    val remote = RemoteDataSource()
    val repository = StockRepository(remote, observable)

    StockViewModel(repository, observable) {
        StockScreen().render(stockPrice = it)
    }

}