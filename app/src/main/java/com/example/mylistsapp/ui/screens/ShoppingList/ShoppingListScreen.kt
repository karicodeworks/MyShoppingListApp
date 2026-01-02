import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier


@Composable
fun ShoppingListScreen(
    viewModel: ShoppingListViewModel
) {
    val state by viewModel.uiState.collectAsState()
    var editingItem by remember { mutableStateOf<ShoppingItem?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        ShoppingListContent(state = state, onAddClick = {
            editingItem = null
            showDialog = true
        }, onEdit = {
            editingItem = it
            showDialog = true
        }, onDelete = {
            viewModel.deleteItem(it)
        })

        if (showDialog) {
            AddEditItemDialog(item = editingItem, onConfirm = { name, qty, price ->
                if (editingItem == null) {
                    viewModel.addItem(name, qty, price)
                } else {
                    viewModel.updateItem(
                        editingItem!!.copy(
                            name = name, quantity = qty, estimatedPrice = price
                        )
                    )
                }
                showDialog = false
            }, onDismiss = { showDialog = false })
        }
    }
}