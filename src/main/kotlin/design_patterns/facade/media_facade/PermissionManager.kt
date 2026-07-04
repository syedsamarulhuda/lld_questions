package design_patterns.facade.media_facade

class PermissionManager {

    suspend fun ensureCameraPermission() {
        println("Checking CAMERA permission")
    }

    suspend  fun ensureMicrophonePermission() {
        println("Checking RECORD_AUDIO permission")
    }

    suspend fun ensureGalleryPermission() {
        println("Checking gallery permission")
    }
}