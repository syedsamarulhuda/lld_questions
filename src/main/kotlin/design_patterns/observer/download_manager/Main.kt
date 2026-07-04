package design_patterns.observer.download_manager

fun main() {

    val observable = DownloadObservable()

    val manager = DownloadManager(observable)

    val notificationBar = NotificationBar("TopBar")
    val downloadList = DownloadList()
    val fileExplorer = FileExplorer()

    observable.subscribeAll(notificationBar)
    observable.subscribeAll(downloadList)
    observable.subscribeAll(fileExplorer)

    manager.startDownload("file-1")
    manager.startDownload("file-2")
    manager.startDownload("file-3")

    Thread.sleep(500)

    manager.pause("file-1")

    Thread.sleep(1000)

    manager.resume("file-1")

    Thread.sleep(5000)
}