// TheaterRepository.java
package santoshi.movie_ticket_booking.repository;

import santoshi.movie_ticket_booking.entities.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TheaterRepository extends JpaRepository<Theater, Long> {
    List<Theater> findByCityId(Long cityId);
}