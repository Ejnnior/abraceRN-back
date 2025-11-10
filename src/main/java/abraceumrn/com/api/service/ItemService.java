package abraceumrn.com.api.service;

// Imports do seu projeto
import abraceumrn.com.api.domain.enumItem.ItemType;
import abraceumrn.com.api.domain.items.Item;
import abraceumrn.com.api.domain.items.ItemDTO; // <-- Usa o DTO correto
import abraceumrn.com.api.domain.repository.ItemRepository;

// Imports do Spring e Java
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // --- MÉTODOS DE FILTRAGEM ---
    
    // (Filtro principal que o Controller usa)
    public Page<Item> listItems(ItemType category, String itemName, String size, String type, Pageable pageable) {
        return itemRepository.findWithFilters(itemName, category, type, size, pageable);
    }
    
    // (Filtro em cascata que o Controller usa)
    public List<String> getTypesByCategory(ItemType category) {
        return itemRepository.findDistinctTypesByCategory(category);
    }

    // --- MÉTODOS DE DADOS ---

    // (Total de itens que o Controller usa)
    public Integer totalOfItem () {
        Integer total = itemRepository.getSumOfAllQuantities();
        if (total == null) {
            return 0;
        }
        return total;
    }

    // (Registro de item que o Controller usa)
    public void registerItems(ItemDTO dto) {
        // Usa a entidade 'Item' e o 'ItemDTO' corretos
        itemRepository.save(new Item(dto));
    }

    // (Delete que o Controller usa)
    public void deleteItem(Long id) {
        Item item = itemRepository.getReferenceById(id);
        item.deleteItem(); // (Usa a exclusão lógica do seu Item.java)
    }

    // (Update que o Controller usa)
    public void updateItemId(Long id, ItemDTO itemDTO) {
        Item item = itemRepository.getReferenceById(id);
        item.putItem(itemDTO); // (Usa o método de update do seu Item.java)
    }
}
