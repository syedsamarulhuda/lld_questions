package design_patterns.factory.payment

fun main() {
    Registry.registerPaymentModes()

    val paymentMode = PaymentModeFactory.getPaymentMode("pay_later")
    val processor = PaymentProcessor(paymentMode)
    processor.process(PaymentRequest(amount = 60.0))
}