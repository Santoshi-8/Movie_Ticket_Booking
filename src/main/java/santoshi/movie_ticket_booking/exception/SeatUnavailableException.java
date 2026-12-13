// SeatUnavailableException.java
package santoshi.movie_ticket_booking.exception;

public class SeatUnavailableException extends RuntimeException {
    public SeatUnavailableException(String message) {
        super(message);
    }
}