package design_patterns.startegy.login_strategy

class BiometricStrategy(
    private val biometricManager: BiometricManager
) : AuthStrategy {

    override suspend fun authenticate(): AuthResult {

        return if (biometricManager.authenticate()) {
            AuthResult.Success
        } else {
            AuthResult.Failure("Biometric authentication failed")
        }
    }
}