package kz.pgrlv.roombook_api.booking;

import jakarta.persistence.EntityNotFoundException;
import kz.pgrlv.roombook_api.booking.dto.BookingDto;
import kz.pgrlv.roombook_api.room.Room;
import kz.pgrlv.roombook_api.room.RoomRepository;
import kz.pgrlv.roombook_api.room.RoomStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.OffsetDateTime;

@Service
@AllArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final RoomRepository roomRepository;

    public BookingDto reserveRoom(BookingDto bookingDto) {
        OffsetDateTime start = bookingDto.getStartsAt();
        OffsetDateTime end = bookingDto.getEndsAt();

        if (!end.isAfter(start)){
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (start.isBefore(OffsetDateTime.now())){
            throw new IllegalArgumentException("Start time is in the past");
        }

        if (bookingRepository.existsOverlappingBooking(
                bookingDto.getRoomId(),
                start,
                end,
                BookingStatus.ACTIVE
        )){
            throw new IllegalArgumentException("The room is occupied at this time.");
        }

        Room room = roomRepository.findById(bookingDto.getRoomId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with " + bookingDto.getRoomId() + " id not found!"));

        if (room.getStatus().equals(RoomStatus.UNAVAILABLE)){
            throw new IllegalArgumentException("Room is unavailable");
        }
        if (room.getCapacity() < bookingDto.getParticipantCount()){
            throw new IllegalArgumentException("There isn't enough space in the room");
        }

        Booking newBooking = bookingMapper.toEntity(bookingDto, room);
        return bookingMapper.toDto(bookingRepository.save(newBooking));
    }
}
