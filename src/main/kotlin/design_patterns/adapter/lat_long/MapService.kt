package design_patterns.adapter.lat_long

interface MapService {
    fun display(location: LatLng, zoom: Int)
}