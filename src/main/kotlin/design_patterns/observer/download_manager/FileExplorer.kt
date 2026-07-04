package design_patterns.observer.download_manager

class FileExplorer : DownloadObserver {

    override fun onDownloadUpdated(
        download: DownloadInfo
    ) {

        if (download.state == DownloadState.COMPLETED) {
            println(
                "FileExplorer -> Refreshing for ${download.id}"
            )
        }
    }
}