// ScreenRepository.java
package santoshi.movie_ticket_booking.repository;

import santoshi.movie_ticket_booking.entities.Screen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {
    List<Screen> findByTheaterId(Long theaterId);
}