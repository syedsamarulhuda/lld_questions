package design_patterns.observer.download_manager

import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.CopyOnWriteArraySet

class DownloadObservable {

    private val specificObservers = ConcurrentHashMap<String, CopyOnWriteArraySet<DownloadObserver>>()

    private val globalObservers = CopyOnWriteArraySet<DownloadObserver>()

    fun subscribe(downloadId: String, observer: DownloadObserver) {
        specificObservers
            .computeIfAbsent(downloadId) { CopyOnWriteArraySet() }
            .add(observer)
    }

    fun subscribeAll(observer: DownloadObserver) {
        globalObservers.add(observer)
    }

    fun unsubscribe(downloadId: String, observer: DownloadObserver) {
        specificObservers[downloadId]?.remove(observer)
    }

    fun unsubscribeAll(observer: DownloadObserver) {
        globalObservers.remove(observer)
    }

    fun notify(downloadInfo: DownloadInfo) {

        specificObservers[downloadInfo.id]
            ?.forEach {
                it.onDownloadUpdated(downloadInfo)
            }

        globalObservers.forEach {
            it.onDownloadUpdated(downloadInfo)
        }
    }
}