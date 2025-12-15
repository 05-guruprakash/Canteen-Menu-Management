package tate.canteen_menu_management.controller;

import tate.canteen_menu_management.dto.ItemRequestDTO;
import tate.canteen_menu_management.entity.Item;
import tate.canteen_menu_management.service.ItemService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @PostMapping
    public Item createItem(@Valid @RequestBody ItemRequestDTO dto) {
        return service.addItem(dto);
    }

    @GetMapping
    public List<Item> getItems() {
        return service.getAllItems();
    }

    @PutMapping("/{id}")
    public Item updateItem(@PathVariable Long id,
                           @Valid @RequestBody ItemRequestDTO dto) {
        return service.updateItem(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteItem(@PathVariable Long id) {
        service.deleteItem(id);
        return "Item deleted successfully";
    }
}
