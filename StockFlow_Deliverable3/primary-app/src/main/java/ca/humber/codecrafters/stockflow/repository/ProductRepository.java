package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
public interface ProductRepository extends JpaRepository<Product,Long>, JpaSpecificationExecutor<Product> {
 boolean existsBySkuIgnoreCase(String sku);
 boolean existsBySkuIgnoreCaseAndIdNot(String sku,Long id);
}
