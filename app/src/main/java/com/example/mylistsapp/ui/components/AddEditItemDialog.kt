import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun AddEditItemDialog(
    item: ShoppingItem?,
    onConfirm:(String,Int,Double) -> Unit,
    onDismiss: () -> Unit
){
    var name by remember { mutableStateOf(item?.name ?:"")}
    var quantity by remember { mutableStateOf(item?.quantity?.toString() ?:"") }
    var price by remember { mutableStateOf(item?.estimatedPrice?.toString() ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton (
                onClick = {
                    onConfirm(
                        name,
                        quantity.toIntOrNull() ?: 1,
                        price.toDoubleOrNull() ?: 0.0
                    )
                }
            ){
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        title = {
            Text(if(item == null) "Add Item" else "Edit Item" )
        },
        text = {
            Column {
                TextField(
                    value = name,
                    onValueChange = {name=it},
                    label = {Text("Name")}
                )
                TextField(
                    value = quantity,
                    onValueChange = {quantity=it},
                    label = {Text("Quantity")}
                )
                TextField(
                    value = price,
                    onValueChange = {price=it},
                    label = {Text("Price")}
                )
            }
        }
    )
}