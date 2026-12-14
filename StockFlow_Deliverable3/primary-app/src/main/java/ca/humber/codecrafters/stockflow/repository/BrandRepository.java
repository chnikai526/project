package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BrandRepository extends JpaRepository<Brand,Long> {}
