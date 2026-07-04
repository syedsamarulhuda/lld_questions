package design_patterns.facade.media_facade

import design_patterns.facade.media_facade.audio.AudioManager
import design_patterns.facade.media_facade.camera.CameraManager
import design_patterns.facade.media_facade.gallery.GalleryManager
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

    val viewModel = MediaViewModel(
        MediaFacade(
            cameraManager = CameraManager(),
            audioManager = AudioManager(),
            galleryManager = GalleryManager(),
            permissionManager = PermissionManager()
        )
    )

    viewModel.takePhoto()

    viewModel.openGallery()

    viewModel.recordAudio()

    delay(5000)

    viewModel.clear()
}