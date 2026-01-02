data class ShoppingItem(
    val id: Long = 0L,
    val name: String,
    val quantity: Int,
    val estimatedPrice: Double,
    val isChecked: Boolean
){
    val totalPrice: Double
        get() = quantity * estimatedPrice
}