package design_patterns.adapter.payment_gateway

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class CheckoutViewModel(
    private val processor: PaymentProcessor
) {
    // Manual scope — equivalent to viewModelScope
    private val scope = CoroutineScope(Dispatchers.Default)

    fun checkout(amount: Double) {
        scope.launch {
            val paymentResult = processor.processPayment(amount)
            if (paymentResult.success) {
                println("Payment Successful! Transaction Id: ${paymentResult.transactionId}")
            } else {
                println("Payment Failed! Reason: ${paymentResult.errorMessage}")
            }
        }
    }

    fun clear() {
        scope.cancel()
    }
}