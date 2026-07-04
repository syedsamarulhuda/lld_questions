package design_patterns.adapter.payment_gateway.strip

import design_patterns.adapter.payment_gateway.PaymentGatewayType
import design_patterns.adapter.payment_gateway.PaymentProcessor
import design_patterns.adapter.payment_gateway.PaymentResult

class StripePaymentAdapter(
    private val stripe: StripePaymentSDK
) : PaymentProcessor {

    override val gateWayType: PaymentGatewayType = PaymentGatewayType.STRIP

    override suspend fun processPayment(amount: Double): PaymentResult {
        return try {
            stripe.makePayment(amount.toFloat(), "INR")
            return PaymentResult(stripe.getTransactionId(), true)
        } catch (e: Exception) {
            // Translate SDK exception to domain result
            PaymentResult(
                transactionId = "",
                success = false,
                errorMessage = "Payment failed: ${e.message}"
            )
        }
    }
}