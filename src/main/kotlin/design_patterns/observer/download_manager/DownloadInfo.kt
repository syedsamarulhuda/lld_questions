package design_patterns.observer.download_manager

data class DownloadInfo(
    val id: String,
    val progress: Int,
    val state: DownloadState
)