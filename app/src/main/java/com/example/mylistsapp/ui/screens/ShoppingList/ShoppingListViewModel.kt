import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingListViewModel(
    private val repository: ShoppingRepository
): ViewModel(){
    val uiState: StateFlow<ShoppingListState> = repository.items.map {
        items -> ShoppingListState(
            items = items,
            totalEstimate = items.sumOf { it.totalPrice }
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        ShoppingListState()
    )

    fun addItem(
        name:String,
        quantity: Int,
        estimatedPrice: Double
    ){
        viewModelScope.launch {
            repository.addItem(
                ShoppingItem(
                    name = name,
                    quantity = quantity,
                    estimatedPrice = estimatedPrice,
                    isChecked = false
                )
            )
        }
    }

    fun updateItem(item: ShoppingItem){
        viewModelScope.launch {
            repository.updateItem(item)
        }
    }

    fun deleteItem(item: ShoppingItem){
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }

}