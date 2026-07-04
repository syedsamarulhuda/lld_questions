package design_patterns.factory.payment

class PaymentProcessor(
    private val paymentMode: PaymentMode
) {

    fun process(request: PaymentRequest) {
      //  if (validationExecutor.validate(request)) {
            paymentMode.pay(request)
//        } else {
//            println("Payment Mode ${paymentMode.paymentType} Validation Failed")
//        }
    }
}