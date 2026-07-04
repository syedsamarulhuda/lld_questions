package design_patterns.facade.checkout_facade

class PaymentService {

    suspend fun charge(amount: Double): PaymentResult {
        return PaymentResult.Success("Payment Successful $amount")
    }

    suspend fun refund(amount: Double) {
        println("Refund Scheduled for amount: $amount")
    }
}