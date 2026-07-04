package design_patterns.adapter.payment_gateway.razorpay

import design_patterns.adapter.payment_gateway.PaymentGatewayType
import design_patterns.adapter.payment_gateway.PaymentProcessor
import design_patterns.adapter.payment_gateway.PaymentResult

class RazorPayPaymentAdapter(
    private val razorPaySdk: RazorPaySdk
) : PaymentProcessor {

    override val gateWayType: PaymentGatewayType = PaymentGatewayType.RAZORPAY

    override suspend fun processPayment(amount: Double): PaymentResult {
        return try {
            razorPaySdk.makePayment(amount.toFloat(), "INR")
            return PaymentResult(razorPaySdk.getTransactionId(), true)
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