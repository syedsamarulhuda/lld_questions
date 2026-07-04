package design_patterns.facade.media_facade

import design_patterns.facade.media_facade.audio.AudioManager
import design_patterns.facade.media_facade.audio.AudioResult
import design_patterns.facade.media_facade.camera.CameraManager
import design_patterns.facade.media_facade.camera.PhotoResult
import design_patterns.facade.media_facade.gallery.GalleryManager
import design_patterns.facade.media_facade.gallery.GalleryResult

class MediaFacade(
    private val permissionManager: PermissionManager,
    private val cameraManager: CameraManager,
    private val audioManager: AudioManager,
    private val galleryManager: GalleryManager
) {

    suspend  fun capturePhoto(): PhotoResult {
        permissionManager.ensureCameraPermission()

        val session = cameraManager.openCamera()

        try {
            return cameraManager.capture(session)
        } finally {
            cameraManager.closeCamera(session)
        }
    }

    suspend  fun recordAudio(): AudioResult {

        permissionManager.ensureMicrophonePermission()

        val session = audioManager.openMicrophone()

        try {
            return audioManager.record(session)
        } finally {
            audioManager.closeMicrophone(session)
        }
    }

    suspend  fun pickFromGallery(): GalleryResult {

        permissionManager.ensureGalleryPermission()

        val session = galleryManager.openGallery()

        try {
            return galleryManager.pickImage(session)
        } finally {
            galleryManager.closeGallery(session)
        }
    }
}