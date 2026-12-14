package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
public interface WarehouseRepository extends JpaRepository<Warehouse,Long> {}
