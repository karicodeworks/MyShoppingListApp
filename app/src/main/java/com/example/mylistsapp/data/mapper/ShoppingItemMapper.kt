fun ShoppingItemEntity.toDomain()=ShoppingItem(
    id = id,
    name = name,
    quantity = quantity,
    estimatedPrice = estimatedPrice,
    isChecked = isChecked
)

fun ShoppingItem.toEntity()=ShoppingItemEntity(
    id = id,
    name = name,
    quantity = quantity,
    estimatedPrice = estimatedPrice,
    isChecked = isChecked
)