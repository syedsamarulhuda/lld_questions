package kotlin_prep.deligation_prep

class FirebaseAnalytics : Analytics {
    override fun log(event: String) {
        println("Firebase: $event")
    }
}