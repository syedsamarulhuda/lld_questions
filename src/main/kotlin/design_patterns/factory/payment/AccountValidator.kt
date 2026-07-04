package design_patterns.factory.payment

class AccountValidator : PaymentValidator {

    override fun isValid(request: PaymentRequest): Boolean {
        println("Account Validation")
        return true
    }
}