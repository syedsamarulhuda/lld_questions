package design_patterns.singleton.analytics_manager

import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit

class AnalyticsManager {
    companion object {
        private const val BATCH_SIZE = 20
        private const val FLUSH_INTERVAL_SEC = 3L

        @Volatile
        private var INSTANCE: AnalyticsManager? = null

        fun initialize(): AnalyticsManager {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: AnalyticsManager().also {
                    INSTANCE = it
                    it.init() // start scheduler + load persisted events
                }
            }
        }

        fun getInstance(): AnalyticsManager =
            INSTANCE ?: throw IllegalStateException(
                "AnalyticsManager not initialized"
            )
    }

    // Thread-safe queue — lock-free, FIFO
    private val eventQueue = ConcurrentLinkedQueue<AnalyticsEvent>()

    // Single background thread for scheduling
    private val scheduler = Executors.newSingleThreadScheduledExecutor()

    fun init() {
        loadPersistedEvents() // crash recovery
        startScheduler()      // time-based flush
    }

    // Called from any feature module — thread-safe
    fun trackEvent(name: String, properties: Map<String, String> = emptyMap()) {
        eventQueue.add(AnalyticsEvent(name, properties))
        if (eventQueue.size >= BATCH_SIZE) {
            flush()
        }
    }

    // Drain queue atomically
    private fun drainQueue(): List<AnalyticsEvent> {
        val events = mutableListOf<AnalyticsEvent>()
        while (eventQueue.isNotEmpty()) {
            eventQueue.poll()?.let { events.add(it) }
        }
        return events
    }

    @Synchronized
    fun flush() {
        val events = drainQueue()
        if (events.isEmpty()) return

        persistToDisk(events)   // crash safety first

        try {
            sendToServer(events)
            clearFromDisk()     // only clear on success
        } catch (e: Exception) {
            reEnqueueEvents(events) // retry next flush
        }
    }

    private fun startScheduler() {
        scheduler.scheduleAtFixedRate(
            { flush() },
            FLUSH_INTERVAL_SEC,
            FLUSH_INTERVAL_SEC,
            TimeUnit.SECONDS
        )
    }

    private fun sendToServer(events: List<AnalyticsEvent>) {
        println("Sending ${events.size} events to server")
        // Retrofit / Ktor API call here
    }

    private fun persistToDisk(events: List<AnalyticsEvent>) {
        // SharedPreferences or Room — serialize events as JSON
        println("Persisting ${events.size} events to disk")
    }

    private fun clearFromDisk() {
        println("Clearing persisted events")
    }

    private fun loadPersistedEvents() {
        // On app launch — load any unset events back into queue
        println("Loading persisted events on startup")
    }

    private fun reEnqueueEvents(events: List<AnalyticsEvent>) {
        events.forEach { eventQueue.add(it) }
    }
}