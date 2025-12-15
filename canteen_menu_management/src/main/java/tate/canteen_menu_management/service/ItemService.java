package tate.canteen_menu_management.service;

import tate.canteen_menu_management.dto.ItemRequestDTO;
import tate.canteen_menu_management.entity.Item;
import tate.canteen_menu_management.exception.ItemNotFoundException;
import tate.canteen_menu_management.repository.ItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public Item addItem(ItemRequestDTO dto) {
        Item item = new Item();
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setCategory(dto.getCategory());
        item.setAvailability(dto.getAvailability());
        return repository.save(item);
    }

    public List<Item> getAllItems() {
        return repository.findAll();
    }

    public Item updateItem(Long id, ItemRequestDTO dto) {
        Item item = repository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item not found with id " + id));

        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setCategory(dto.getCategory());
        item.setAvailability(dto.getAvailability());

        return repository.save(item);
    }

    public void deleteItem(Long id) {
        Item item = repository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item not found with id " + id));

        repository.delete(item);
    }
}
