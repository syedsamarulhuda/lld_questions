package design_patterns.adapter.payment_gateway

import design_patterns.adapter.payment_gateway.razorpay.RazorPayPaymentAdapter
import design_patterns.adapter.payment_gateway.razorpay.RazorPaySdk
import design_patterns.adapter.payment_gateway.strip.StripePaymentAdapter
import design_patterns.adapter.payment_gateway.strip.StripePaymentSDK

object GateWayRegistration {


    fun register() {
        registerRazorPay()
        registerStrip()
    }


    private fun registerRazorPay() {
        val razorPaySdk = RazorPaySdk()
        PaymentProcessorFactory.register { RazorPayPaymentAdapter(razorPaySdk) }
    }

    private fun registerStrip() {
        val stripSdk = StripePaymentSDK()
        PaymentProcessorFactory.register { StripePaymentAdapter(stripSdk) }
    }

}