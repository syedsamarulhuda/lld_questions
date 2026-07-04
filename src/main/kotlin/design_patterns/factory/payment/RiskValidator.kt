package design_patterns.factory.payment

class RiskValidator : PaymentValidator {

    override fun isValid(request: PaymentRequest): Boolean {
        println("Risk Validation")

        return true
    }
}