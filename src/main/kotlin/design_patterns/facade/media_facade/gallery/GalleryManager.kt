package design_patterns.facade.media_facade.gallery

class GalleryManager {

    suspend fun openGallery(): GallerySession {
        println("Gallery opened")
        return GallerySession("gallery_001")
    }

    suspend fun pickImage(
        session: GallerySession
    ): GalleryResult {

        println("Picking image using ${session.id}")

        return GalleryResult("beach.jpg")
    }

    suspend fun closeGallery(
        session: GallerySession
    ) {
        println("Gallery closed")
    }
}