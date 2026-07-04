package design_patterns.facade.media_facade.camera

class CameraManager {

    suspend fun openCamera(): CameraSession {
        println("Camera opened")
        return CameraSession("cam_001")
    }

    suspend fun capture(
        session: CameraSession
    ): PhotoResult {

        println("Capturing using ${session.id}")

        return PhotoResult("photo.jpg", "user/gallery", System.currentTimeMillis())
    }

    suspend fun closeCamera(
        session: CameraSession
    ) {
        println("Camera closed ${session.id}")
    }
}