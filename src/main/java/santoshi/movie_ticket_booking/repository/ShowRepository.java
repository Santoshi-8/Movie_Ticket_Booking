// ShowRepository.java
package santoshi.movie_ticket_booking.repository;

import santoshi.movie_ticket_booking.entities.Show;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    // Prevents overlapping shows on the same screen
    @Query("""
        SELECT COUNT(s) > 0 FROM Show s
        WHERE s.screen.id = :screenId
          AND s.startTime < :endTime
          AND s.endTime > :startTime
    """)
    boolean existsOverlappingShow(
            @Param("screenId") Long screenId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    @Query("""
        SELECT s FROM Show s
        JOIN FETCH s.movie
        JOIN FETCH s.screen sc
        JOIN FETCH sc.theater t
        WHERE s.movie.id = :movieId
          AND t.city.id = :cityId
          AND s.startTime >= :fromTime
        ORDER BY s.startTime ASC
    """)
    List<Show> findShowsByMovieAndCity(
            @Param("movieId") Long movieId,
            @Param("cityId") Long cityId,
            @Param("fromTime") LocalDateTime fromTime
    );
}