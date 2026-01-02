import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shopping_item")
data class ShoppingItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id:Long =  0L,
    val name:String,
    val quantity:Int,
    val estimatedPrice:Double,
    val isChecked:Boolean
)