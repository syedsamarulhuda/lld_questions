package design_patterns.observer.download_manager

interface DownloadObserver {
    fun onDownloadUpdated(download: DownloadInfo)
}