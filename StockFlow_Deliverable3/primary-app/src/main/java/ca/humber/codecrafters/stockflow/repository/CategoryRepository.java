package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category,Long> {}
