package kz.pgrlv.roombook_api;

import kz.pgrlv.roombook_api.booking.exceptions.BookingConflictException;
import kz.pgrlv.roombook_api.booking.exceptions.BookingNotFoundException;
import kz.pgrlv.roombook_api.booking.exceptions.InvalidBookingException;
import kz.pgrlv.roombook_api.room.exceptions.RoomNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception e){
        return ResponseEntity.status(500).body(e.getMessage());
    }

    @ExceptionHandler(exception = {
            RoomNotFoundException.class,
            BookingNotFoundException.class})
    public ResponseEntity<String> handleNotFound(Exception e){
        return ResponseEntity.status(404).body(e.getMessage());
    }

    @ExceptionHandler(BookingConflictException.class)
    public ResponseEntity<String> handleConflict(Exception e){
        return ResponseEntity.status(409).body(e.getMessage());
    }

    @ExceptionHandler(InvalidBookingException.class)
    public ResponseEntity<String> handleBadRequest(Exception e){
        return ResponseEntity.status(400).body(e.getMessage());
    }
}
