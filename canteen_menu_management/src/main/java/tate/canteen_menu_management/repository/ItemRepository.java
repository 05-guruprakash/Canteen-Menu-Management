package tate.canteen_menu_management.repository;


import tate.canteen_menu_management.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
