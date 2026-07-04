package design_patterns.observer.download_manager

import kotlin.concurrent.thread

class DownloadTask(
    private val id: String,
    private val observable: DownloadObservable
) {

    @Volatile
    private var state = DownloadState.QUEUED

    @Volatile
    private var progress = 0

    fun start() {

        state = DownloadState.DOWNLOADING

        thread(name = "download-$id") {

            while (true) {

                if (state == DownloadState.COMPLETED ||
                    state == DownloadState.FAILED
                ) {
                    break
                }


                if (state == DownloadState.PAUSED) {
                    Thread.sleep(500)
                    continue
                }

                Thread.sleep(100)

                progress += 10

                if (progress >= 100) {
                    progress = 100
                    state = DownloadState.COMPLETED

                    observable.notify(
                        DownloadInfo(id, progress, state)
                    )

                    break
                }

                observable.notify(
                    DownloadInfo(
                        id,
                        progress,
                        state
                    )
                )
            }

//            state = DownloadState.COMPLETED
//
//            observable.notify(
//                DownloadInfo(
//                    id,
//                    100,
//                    state
//                )
//            )
        }
    }

    fun pause() {
        state = DownloadState.PAUSED

        observable.notify(
            DownloadInfo(id, progress, state)
        )
    }

    fun resume() {
        state = DownloadState.DOWNLOADING

        observable.notify(
            DownloadInfo(id, progress, state)
        )
    }
}