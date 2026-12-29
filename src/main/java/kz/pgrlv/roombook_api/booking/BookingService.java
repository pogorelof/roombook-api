package kz.pgrlv.roombook_api.booking;

import jakarta.persistence.EntityNotFoundException;
import kz.pgrlv.roombook_api.booking.dto.BookingRequestDto;
import kz.pgrlv.roombook_api.booking.dto.BookingResponseDto;
import kz.pgrlv.roombook_api.room.Room;
import kz.pgrlv.roombook_api.room.RoomRepository;
import kz.pgrlv.roombook_api.room.RoomStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@AllArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final RoomRepository roomRepository;

    public BookingResponseDto reserveRoom(BookingRequestDto bookingRequestDto) {
        OffsetDateTime start = bookingRequestDto.getStartsAt();
        OffsetDateTime end = bookingRequestDto.getEndsAt();

        if (!end.isAfter(start)){
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (start.isBefore(OffsetDateTime.now())){
            throw new IllegalArgumentException("Start time is in the past");
        }

        if (bookingRepository.existsOverlappingBooking(
                bookingRequestDto.getRoomId(),
                start,
                end,
                BookingStatus.ACTIVE
        )){
            throw new IllegalArgumentException("The room is occupied at this time.");
        }

        Room room = roomRepository.findById(bookingRequestDto.getRoomId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with " + bookingRequestDto.getRoomId() + " id not found!"));

        if (room.getStatus().equals(RoomStatus.UNAVAILABLE)){
            throw new IllegalArgumentException("Room is unavailable");
        }
        if (room.getCapacity() < bookingRequestDto.getParticipantCount()){
            throw new IllegalArgumentException("There isn't enough space in the room");
        }

        Booking newBooking = bookingMapper.toEntity(bookingRequestDto, room);
        return bookingMapper.toDto(bookingRepository.save(newBooking));
    }
}
