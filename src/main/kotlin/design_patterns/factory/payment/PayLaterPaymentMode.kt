package design_patterns.factory.payment

class PayLaterPaymentMode:PaymentMode {
    override val paymentType: String ="pay_later"

    override fun pay(request: PaymentRequest) {
      println("${request.amount} paid using pay later.")
    }
}