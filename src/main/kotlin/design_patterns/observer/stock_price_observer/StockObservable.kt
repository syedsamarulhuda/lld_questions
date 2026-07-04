package design_patterns.observer.stock_price_observer

import java.util.concurrent.CopyOnWriteArraySet
import java.util.concurrent.atomic.AtomicReference

class StockObservable {

    private val observers = CopyOnWriteArraySet<StockObserver>()
    private val latestState = AtomicReference<StockState>(StockState.Loading)

    fun register(observer: StockObserver) {

        observers.add(observer)

        observer.onStockChange(
            latestState.get()
        )
    }

    fun unregister(observer: StockObserver) {
        observers.remove(observer)
    }

    fun emit(state: StockState) {

        latestState.set(state)

        observers.forEach {
            it.onStockChange(state)
        }
    }
}