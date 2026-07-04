package design_patterns.observer.download_manager

class NotificationBar(
    private val name: String
) : DownloadObserver {

    override fun onDownloadUpdated(
        download: DownloadInfo
    ) {
        if (download.state == DownloadState.COMPLETED) {
            println(
                "$name -> ${download.id} : ${download.progress}%"
            )
        }
    }
}