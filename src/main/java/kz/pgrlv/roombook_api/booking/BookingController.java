package kz.pgrlv.roombook_api.booking;

import jakarta.validation.Valid;
import kz.pgrlv.roombook_api.booking.dto.BookingRequestDto;
import kz.pgrlv.roombook_api.booking.dto.BookingResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
@AllArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    BookingResponseDto reserveRoom(@Valid @RequestBody BookingRequestDto bookingResponseDto){
        return bookingService.reserveRoom(bookingResponseDto);
    }
}
