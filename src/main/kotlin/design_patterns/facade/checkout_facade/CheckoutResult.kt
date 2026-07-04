package design_patterns.facade.checkout_facade

sealed class CheckoutResult {

    data class Success(
        val message: String
    ) : CheckoutResult()

    data class OutOfStock(
        val message: String
    ) : CheckoutResult()

}