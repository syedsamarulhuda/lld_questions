package design_patterns.facade.checkout_facade

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch

class CheckoutViewModel(
    private val checkoutFacade: CheckoutFacade
) {
    private val scope = CoroutineScope(Dispatchers.Default)

    fun checkout() {
        scope.launch {
            checkoutFacade.checkout()
        }
    }

    fun clear() {
        scope.cancel()
    }
}