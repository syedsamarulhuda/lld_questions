package design_patterns.adapter.payment_gateway

data class PaymentResult(
    val transactionId: String,
    val success: Boolean,
    val errorMessage: String? = null
)