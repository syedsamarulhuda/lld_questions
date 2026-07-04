package design_patterns.observer.stock_price_observer

class StockViewModel(
    private val repository: StockRepository,
    private val observable: StockObservable,
    private val data: (StockPrice) -> Unit
) : StockObserver {

    init {

        observable.register(this)

        repository.start()
    }

    override fun onStockChange(state: StockState) {

        when (state) {

            is StockState.Updated -> {

                println(
                    "ViewModel processing ${state.stock.price}"
                )
                data.invoke(state.stock)

            }

            StockState.Loading -> {}

            is StockState.Error -> {}
        }
    }


    fun clear() {

        observable.unregister(this)

        repository.stop()
    }
}