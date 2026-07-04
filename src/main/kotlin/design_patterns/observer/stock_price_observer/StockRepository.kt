package design_patterns.observer.stock_price_observer

class StockRepository(
    private val remote: RemoteDataSource,
    private val observable: StockObservable
) {

    init {
        remote.setListener { stock ->
            observable.emit(
                StockState.Updated(stock)
            )
        }
    }

    fun start() {
        remote.init()
    }

    fun stop() {
        remote.stop()
    }
}