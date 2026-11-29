package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Inventory;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
public interface InventoryRepository extends JpaRepository<Inventory,Long> {
 @Query("select i from Inventory i join fetch i.product join fetch i.warehouse order by i.quantityInStock asc") List<Inventory> findAllWithDetails();
 @Query("select coalesce(sum(i.quantityInStock),0) from Inventory i") Long totalUnits();
 @Query("select count(i) from Inventory i where i.quantityInStock <= i.reorderLevel") Long lowStockCount();
 List<Inventory> findByProductIdOrderByWarehouseNameAsc(Long productId);
}
