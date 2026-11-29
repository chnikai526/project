package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SupplierRepository extends JpaRepository<Supplier,Long> {}
