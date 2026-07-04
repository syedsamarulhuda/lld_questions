package design_patterns.observer.download_manager

class DownloadList : DownloadObserver {

    override fun onDownloadUpdated(
        download: DownloadInfo
    ) {
        if (download.state == DownloadState.COMPLETED) {
            println(
                "List -> ${download.id} : ${download.state}"
            )
        }
    }
}
