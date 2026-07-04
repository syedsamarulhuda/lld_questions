package design_patterns.factory.payment

class AmountValidator : PaymentValidator {


    override fun isValid(request: PaymentRequest): Boolean {
        println("Amount Validation.")

        return request.amount > 0
    }
}