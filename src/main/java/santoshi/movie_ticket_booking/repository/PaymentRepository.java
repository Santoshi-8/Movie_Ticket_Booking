// PaymentRepository.java
package santoshi.movie_ticket_booking.repository;

import santoshi.movie_ticket_booking.entities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByBookingId(Long bookingId);
}
