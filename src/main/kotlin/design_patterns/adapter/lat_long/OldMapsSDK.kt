package design_patterns.adapter.lat_long

class OldMapsSDK {
    fun showLocation(lat: Double, lng: Double, zoomLevel: Int) {
        println("Showing location: $lat, $lng at zoom $zoomLevel")
    }
}