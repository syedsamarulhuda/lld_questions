package design_patterns.facade.checkout_facade

class InventoryService {

    private val reservedItems = mutableListOf<CartItem>()

    suspend fun checkAvailability(items: List<CartItem>): CheckoutResult {
        val mockAAvailability = mockAAvailability(items)

        return if (mockAAvailability) {
            CheckoutResult.OutOfStock("Some Items Are Out Of Stock!")
        } else {
            CheckoutResult.Success("All Items Are Available")
        }
    }

    suspend fun reserveItems(items: List<CartItem>) {
        reservedItems.addAll(items)
    }

    suspend fun releaseReservation() {
        println("Cart Item released")
        reservedItems.clear()
    }

    suspend fun getCheckoutItems() = reservedItems


    private fun mockAAvailability(items: List<CartItem>): Boolean {
        val productStatusMap = HashMap<String, Boolean>()
        productStatusMap["p1001"] = false
        productStatusMap["p1003"] = true
        productStatusMap["p1033"] = false

        items.forEach { item ->
            if (productStatusMap[item.productId] == true) {
                return true
            }
        }
        return false
    }
}