data class ShoppingListState(
    val items: List<ShoppingItem> = emptyList(),
    val totalEstimate: Double = 0.0
)