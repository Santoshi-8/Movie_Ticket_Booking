package santoshi.movie_ticket_booking.entities;
import jakarta.persistence.*;
import lombok.*;

    @Entity
    @Table(name = "cities")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public class City {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true)
        private String name;

        @Column(nullable = false)
        private String state;
    }

