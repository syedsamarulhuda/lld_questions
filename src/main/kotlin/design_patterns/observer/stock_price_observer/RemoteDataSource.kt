package design_patterns.observer.stock_price_observer

import java.util.concurrent.Executors
import java.util.concurrent.ScheduledFuture
import java.util.concurrent.TimeUnit

class RemoteDataSource {

    companion object {
        private const val FLUSH_INTERVAL_SEC = 3L
    }

    private val scheduler =
        Executors.newSingleThreadScheduledExecutor()

    private var scheduledTask: ScheduledFuture<*>? =
        null

    private var price = 0.0
    private var change = 0.0

    private var listener:
            ((StockPrice) -> Unit)? = null

    fun setListener(
        listener: (StockPrice) -> Unit
    ) {
        this.listener = listener
    }

    @Synchronized
    fun init() {

        if (scheduledTask != null) return

        scheduledTask =
            scheduler.scheduleAtFixedRate(
                {
                    generateStockData()
                },
                FLUSH_INTERVAL_SEC,
                FLUSH_INTERVAL_SEC,
                TimeUnit.SECONDS
            )
    }

    private fun generateStockData() {

        synchronized(this) {

            price += 1
            change += 1

            val stock =
                StockPrice(
                    symbol = "RS",
                    price = price,
                    change = change,
                    timestamp = System.currentTimeMillis()
                )

            listener?.invoke(stock)
        }
    }

    fun stop() {
        scheduledTask?.cancel(true)
        scheduler.shutdown()
    }
}