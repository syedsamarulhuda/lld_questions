package design_patterns.factory.payment

interface PaymentMode {
    val paymentType: String
    fun pay(request: PaymentRequest)
}