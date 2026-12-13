// CityRepository.java
package santoshi.movie_ticket_booking.repository;
import santoshi.movie_ticket_booking.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CityRepository extends JpaRepository<City, Long> {
    Optional<City> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
