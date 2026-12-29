package kz.pgrlv.roombook_api.booking;

import jakarta.persistence.EntityNotFoundException;
import kz.pgrlv.roombook_api.booking.dto.BookingRequestDto;
import kz.pgrlv.roombook_api.booking.dto.BookingResponseDto;
import kz.pgrlv.roombook_api.booking.exceptions.BookingConflictException;
import kz.pgrlv.roombook_api.booking.exceptions.BookingNotFoundException;
import kz.pgrlv.roombook_api.booking.exceptions.InvalidBookingException;
import kz.pgrlv.roombook_api.room.Room;
import kz.pgrlv.roombook_api.room.RoomRepository;
import kz.pgrlv.roombook_api.room.RoomStatus;
import kz.pgrlv.roombook_api.room.exceptions.RoomNotFoundException;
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
            throw new InvalidBookingException("End time must be after start time");
        }
        if (start.isBefore(OffsetDateTime.now())){
            throw new InvalidBookingException("Start time is in the past");
        }

        if (bookingRepository.existsOverlappingBooking(
                bookingRequestDto.getRoomId(),
                start,
                end,
                BookingStatus.ACTIVE
        )){
            throw new BookingConflictException("The room is occupied at this time.");
        }

        Room room = roomRepository.findById(bookingRequestDto.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Entity with " + bookingRequestDto.getRoomId() + " id not found!"));

        if (room.getStatus().equals(RoomStatus.UNAVAILABLE)){
            throw new BookingConflictException("Room is unavailable");
        }
        if (room.getCapacity() < bookingRequestDto.getParticipantCount()){
            throw new InvalidBookingException("There isn't enough space in the room");
        }

        Booking newBooking = bookingMapper.toEntity(bookingRequestDto, room);
        return bookingMapper.toDto(bookingRepository.save(newBooking));
    }

    public BookingResponseDto getById(Integer id) {
        return bookingRepository.findById(id)
                .map(bookingMapper::toDto).orElseThrow(
                        () -> new BookingNotFoundException(
                                "Booking with id=" + id + " not found"
                        )
                );
    }
}
