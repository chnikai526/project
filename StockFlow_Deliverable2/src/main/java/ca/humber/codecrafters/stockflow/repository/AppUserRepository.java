package ca.humber.codecrafters.stockflow.repository;
import ca.humber.codecrafters.stockflow.model.AppUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AppUserRepository extends JpaRepository<AppUser,Long> {
 Optional<AppUser> findByEmailIgnoreCase(String email);
 boolean existsByEmailIgnoreCase(String email);
}
