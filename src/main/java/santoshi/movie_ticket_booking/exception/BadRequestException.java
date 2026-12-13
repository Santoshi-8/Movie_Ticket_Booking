// BadRequestException.java
package santoshi.movie_ticket_booking.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}