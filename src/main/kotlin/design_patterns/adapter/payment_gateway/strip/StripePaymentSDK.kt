package design_patterns.adapter.payment_gateway.strip

class StripePaymentSDK {
    fun makePayment(amount: Float, currency: String) { }
    fun getTransactionId(): String = "stripe_123"
}