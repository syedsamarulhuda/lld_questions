package design_patterns.adapter.payment_gateway

interface PaymentProcessor {
    val gateWayType: PaymentGatewayType
   suspend fun processPayment(amount: Double): PaymentResult
}