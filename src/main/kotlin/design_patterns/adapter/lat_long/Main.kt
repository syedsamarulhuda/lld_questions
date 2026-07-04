package design_patterns.adapter.lat_long

fun main() {

    MapServiceAdapter(OldMapsSDK()).display(LatLng(11.1,111.0),34)
}