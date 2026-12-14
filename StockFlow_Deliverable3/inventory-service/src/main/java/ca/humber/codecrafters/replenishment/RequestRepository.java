package ca.humber.codecrafters.replenishment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface RequestRepository extends JpaRepository<StockRequest,Long>{List<StockRequest> findAllByOrderByIdDesc();}
