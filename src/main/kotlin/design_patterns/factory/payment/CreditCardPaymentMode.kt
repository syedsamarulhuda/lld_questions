package design_patterns.factory.payment

class CreditCardPaymentMode : PaymentMode {

    override val paymentType:String = "credit_card"

    override fun pay(request: PaymentRequest) {
        println("${request.amount} Paid Using Credit Card.")
    }

}