package design_patterns.facade.checkout_facade

class NotificationService {

    suspend fun sendOrderConfirmation(orderId: String) {
        println("Order confirmed for Order id : $orderId")
    }

    suspend fun sendPaymentFailure() {
        println("Payment Failed. If any amount deducted will be refund in 5 business days.")
    }
}