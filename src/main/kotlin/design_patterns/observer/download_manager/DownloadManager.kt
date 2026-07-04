package design_patterns.observer.download_manager

import java.util.concurrent.ConcurrentHashMap

class DownloadManager(
    private val observable: DownloadObservable
) {

    private val downloads =
        ConcurrentHashMap<String, DownloadTask>()

    fun startDownload(downloadId: String) {

        val task = DownloadTask(
            downloadId,
            observable
        )

        downloads[downloadId] = task

        observable.notify(
            DownloadInfo(
                downloadId,
                0,
                DownloadState.QUEUED
            )
        )

        task.start()
    }

    fun pause(downloadId: String) {
        downloads[downloadId]?.pause()
    }

    fun resume(downloadId: String) {
        downloads[downloadId]?.resume()
    }
}