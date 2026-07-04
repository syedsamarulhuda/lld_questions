package design_patterns.facade.media_facade.camera

data class PhotoResult(
    val photoId: String,
    val filePath: String,
    val timestamp: Long = System.currentTimeMillis()
)