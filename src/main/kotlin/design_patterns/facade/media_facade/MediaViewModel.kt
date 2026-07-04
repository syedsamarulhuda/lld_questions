package design_patterns.facade.media_facade

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class MediaViewModel(
    private val mediaFacade: MediaFacade
) {
    private val viewModelScope = CoroutineScope(Dispatchers.Default)


    fun takePhoto() {
        viewModelScope.launch {
            val photo = mediaFacade.capturePhoto()
            println(photo.filePath)
            println(photo.photoId)
            println(photo.timestamp)
        }
    }

    fun openGallery() {
        viewModelScope.launch {
            val gallery = mediaFacade.pickFromGallery()
            println(gallery.imageUri)
        }
    }

    fun recordAudio() {
        viewModelScope.launch {
            val record = mediaFacade.recordAudio()
            println(record.path)
            println(record.durationSeconds)
        }
    }

    fun clear() {
        viewModelScope.cancel()
    }
}