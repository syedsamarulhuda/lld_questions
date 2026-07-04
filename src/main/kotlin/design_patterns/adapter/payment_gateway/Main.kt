package design_patterns.adapter.payment_gateway

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking


/*
* Your app integrates a third-party payment SDK — StripePaymentSDK. Your domain layer has its own
* PaymentProcessor interface and PaymentResult model. Design an Adapter that bridges them
* without leaking any Stripe types into your domain or UI layers.
* Also show how you'd swap Stripe for Razorpay without changing a single line in CheckoutViewModel.
* */
fun main() {
    runBlocking {
        GateWayRegistration.register()
        val paymentProcessor = PaymentProcessorFactory.getPaymentMode(PaymentGatewayType.STRIP)
        val viewModel = CheckoutViewModel(paymentProcessor)
        viewModel.checkout(304.0)
        delay(1000)
        viewModel.clear()
    }
}