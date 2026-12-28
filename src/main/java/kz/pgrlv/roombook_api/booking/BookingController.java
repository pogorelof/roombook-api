package kz.pgrlv.roombook_api.booking;

import kz.pgrlv.roombook_api.booking.dto.BookingDto;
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
    BookingDto reserveRoom(@RequestBody BookingDto bookingDto){
        return bookingService.reserveRoom(bookingDto);
    }
}
