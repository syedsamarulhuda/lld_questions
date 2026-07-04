package design_patterns.facade.checkout_facade

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

fun main() {
    runBlocking {
        val checkoutFacade = lazy {
            CheckoutFacade(
                cartService = CartService(),
                inventoryService = InventoryService(),
                paymentService = PaymentService(),
                checkoutService = CheckoutService(),
                notificationService = NotificationService(),
                analyticsService = AnalyticsService()
            )
        }

        val viewModel = CheckoutViewModel(checkoutFacade.value)
        viewModel.checkout()
        delay(1000)
        viewModel.clear()

    }
}