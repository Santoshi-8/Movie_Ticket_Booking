// ShowSeatRepository.java
package santoshi.movie_ticket_booking.repository;

import jakarta.persistence.LockModeType;
import santoshi.movie_ticket_booking.entities.ShowSeat;
import santoshi.movie_ticket_booking.enums.SeatStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface ShowSeatRepository extends JpaRepository<ShowSeat, Long> {

    @Query("""
        SELECT ss FROM ShowSeat ss
        JOIN FETCH ss.seat
        WHERE ss.show.id = :showId
        ORDER BY ss.seat.seatNumber ASC
    """)
    List<ShowSeat> findByShowIdWithSeat(@Param("showId") Long showId);

    // Row-level database lock (SELECT ... FOR UPDATE) for concurrent seat selection
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT ss FROM ShowSeat ss WHERE ss.show.id = :showId AND ss.id IN :showSeatIds")
    List<ShowSeat> findAllByIdAndShowIdForUpdate(
            @Param("showId") Long showId,
            @Param("showSeatIds") List<Long> showSeatIds
    );

    // Used by background scheduler to release expired locks
    List<ShowSeat> findByStatusAndLockedAtBefore(SeatStatus status, LocalDateTime cutoffTime);
}