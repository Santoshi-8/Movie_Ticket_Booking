package santoshi.movie_ticket_booking.entities;
import jakarta.persistence.*;
import lombok.*;
    @Entity
    @Table(name = "theaters")
    @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
    public class Theater {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false)
        private String name;

        @Column(nullable = false)
        private String address;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "city_id", nullable = false)
        private City city;
    }

