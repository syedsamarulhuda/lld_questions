package design_patterns.adapter.lat_long

class MapServiceAdapter(private var oldMapsSDK: OldMapsSDK) : MapService {
    override fun display(location: LatLng, zoom: Int) {
        oldMapsSDK.showLocation(location.lat, location.lng, zoom)

    }
}