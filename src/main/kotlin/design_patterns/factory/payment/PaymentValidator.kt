package design_patterns.factory.payment

interface PaymentValidator {
    fun isValid(request: PaymentRequest): Boolean
}