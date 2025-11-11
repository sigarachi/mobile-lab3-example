import com.example.laba3.data.models.CartItemSpec

object OrderManager {
    private var lastOrder: OrderData? = null

    data class OrderData(
        val total: Double,
        val items: List<OrderItem>
    )

    data class OrderItem(
        val productName: String,
        val price: Double,
        val quantity: Int
    )

    fun saveOrder(cartItems: List<CartItemSpec>, total: Double) {
        val orderItems = cartItems.map { cartItem ->
            OrderItem(
                productName = cartItem.product.name,
                price = cartItem.product.price,
                quantity = cartItem.quantity
            )
        }
        lastOrder = OrderData(total, orderItems)
    }

    fun getLastOrder(): OrderData? {
        return lastOrder
    }

    fun clearLastOrder() {
        lastOrder = null
    }
}