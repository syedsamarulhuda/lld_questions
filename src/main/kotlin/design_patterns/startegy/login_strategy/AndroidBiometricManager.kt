package design_patterns.startegy.login_strategy

class AndroidBiometricManager : BiometricManager {

    override suspend fun authenticate(): Boolean {

        println("Showing Fingerprint Dialog")

        return true
    }
}