package design_patterns.adapter.payment_gateway.razorpay

class RazorPaySdk {
    fun makePayment(amount: Float, currency: String) { }
    fun getTransactionId(): String = "razorpay_123"
}