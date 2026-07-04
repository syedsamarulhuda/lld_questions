package design_patterns.facade.checkout_facade

sealed class PaymentResult {

    data class Success(
        val message: String
    ) : PaymentResult()

    data class Error(
        val message: String
    ) : PaymentResult()
}