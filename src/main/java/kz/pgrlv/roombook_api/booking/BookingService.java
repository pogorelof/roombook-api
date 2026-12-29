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
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final RoomRepository roomRepository;

    public BookingResponseDto reserveRoom(BookingRequestDto bookingRequestDto) {
        OffsetDateTime start = bookingRequestDto.getStartsAt();
        OffsetDateTime end = bookingRequestDto.getEndsAt();

        if (!end.isAfter(start)) {
            throw new InvalidBookingException("End time must be after start time");
        }
        if (start.isBefore(OffsetDateTime.now())) {
            throw new InvalidBookingException("Start time is in the past");
        }

        if (bookingRepository.existsOverlappingBooking(
                bookingRequestDto.getRoomId(),
                start,
                end,
                BookingStatus.ACTIVE
        )) {
            throw new BookingConflictException("The room is occupied at this time.");
        }

        Room room = roomRepository.findById(bookingRequestDto.getRoomId())
                .orElseThrow(() -> new RoomNotFoundException("Entity with " + bookingRequestDto.getRoomId() + " id not found!"));

        if (room.getStatus().equals(RoomStatus.UNAVAILABLE)) {
            throw new BookingConflictException("Room is unavailable");
        }
        if (room.getCapacity() < bookingRequestDto.getParticipantCount()) {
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

    public List<BookingResponseDto> getAllWithFilter(
            Integer roomId, BookingStatus status, OffsetDateTime from, OffsetDateTime to
    ) {
        Specification<Booking> spec = Specification.unrestricted();

        if (roomId != null){
            spec = spec.and(BookingSpecification.byRoomId(roomId));
        }
        if (status != null){
            spec = spec.and(BookingSpecification.byStatus(status));
        }
        if (from != null && to != null){
            spec = spec.and(BookingSpecification.intersection(from, to));
        }

        return bookingRepository.findAll(spec)
                .stream().map(bookingMapper::toDto)
                .toList();
    }

    public BookingResponseDto toggleStatus(Integer id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(
                        () -> new BookingNotFoundException(
                                "Booking with id=" + id + " not found"
                        )
                );

        if (booking.getStatus() == BookingStatus.ACTIVE){
            booking.setStatus(BookingStatus.CANCELLED);
        } else{
            booking.setStatus(BookingStatus.ACTIVE);
        }

        return bookingMapper.toDto(bookingRepository.save(booking));
    }
}
