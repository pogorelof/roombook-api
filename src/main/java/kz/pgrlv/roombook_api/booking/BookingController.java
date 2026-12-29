package kz.pgrlv.roombook_api.booking;

import jakarta.validation.Valid;
import kz.pgrlv.roombook_api.booking.dto.BookingRequestDto;
import kz.pgrlv.roombook_api.booking.dto.BookingResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/bookings")
@AllArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    BookingResponseDto reserveRoom(@Valid @RequestBody BookingRequestDto bookingResponseDto){
        return bookingService.reserveRoom(bookingResponseDto);
    }

    @GetMapping
    List<BookingResponseDto> getBookingsWithFilter(
            @RequestParam(required = false) Integer roomId,
            @RequestParam(required = false) BookingStatus status,
            @RequestParam(required = false) OffsetDateTime from,
            @RequestParam(required = false) OffsetDateTime to
            ){
        return bookingService.getAllWithFilter(roomId, status, from, to);
    }

    @GetMapping("/{id}")
    BookingResponseDto getBookingById(@PathVariable Integer id){
        return bookingService.getById(id);
    }

    @PatchMapping("/status/toggle/{id}")
    BookingResponseDto toggleStatus(@PathVariable Integer id){
        return bookingService.toggleStatus(id);
    }
}
