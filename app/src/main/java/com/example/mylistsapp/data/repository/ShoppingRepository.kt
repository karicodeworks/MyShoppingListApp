import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ShoppingRepository(private val dao : ShoppingDao){
    val items: Flow<List<ShoppingItem>> = dao.getAllItems().map { list -> list.map {it.toDomain()} }

    suspend fun addItem(item:ShoppingItem){
        dao.insertItem(item.toEntity())
    }

    suspend fun updateItem(item: ShoppingItem){
        dao.updateItem(item.toEntity())
    }

    suspend fun deleteItem(item: ShoppingItem){
        dao.deleteItem(item.toEntity())
    }
}
