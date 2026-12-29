package kz.pgrlv.roombook_api.booking;

import kz.pgrlv.roombook_api.booking.dto.BookingRequestDto;
import kz.pgrlv.roombook_api.booking.dto.BookingResponseDto;
import kz.pgrlv.roombook_api.room.Room;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public Booking toEntity(BookingResponseDto dto){
        Booking booking = new Booking();
        booking.setId(dto.getId());
        booking.setEmployeeName(dto.getEmployeeName());
        booking.setEmployeeEmail(dto.getEmployeeEmail());
        booking.setStartsAt(dto.getStartsAt());
        booking.setEndsAt(dto.getEndsAt());
        booking.setParticipantCount(dto.getParticipantCount());
        return booking;
    }

    public Booking toEntity(BookingResponseDto dto, Room room){
        Booking booking = toEntity(dto);
        booking.setRoom(room);
        return booking;
    }

    public Booking toEntity(BookingRequestDto dto){
        Booking booking = new Booking();
        booking.setEmployeeName(dto.getEmployeeName());
        booking.setEmployeeEmail(dto.getEmployeeEmail());
        booking.setStartsAt(dto.getStartsAt());
        booking.setEndsAt(dto.getEndsAt());
        booking.setParticipantCount(dto.getParticipantCount());
        return booking;
    }

    public Booking toEntity(BookingRequestDto dto, Room room){
        Booking booking = toEntity(dto);
        booking.setRoom(room);
        return booking;
    }

    public BookingResponseDto toDto(Booking booking){
        BookingResponseDto dto = new BookingResponseDto();
        dto.setId(booking.getId());
        dto.setEmployeeName(booking.getEmployeeName());
        dto.setEmployeeEmail(booking.getEmployeeEmail());
        dto.setStartsAt(booking.getStartsAt());
        dto.setEndsAt(booking.getEndsAt());
        dto.setParticipantCount(booking.getParticipantCount());
        dto.setStatus(booking.getStatus());
        dto.setRoomId(booking.getRoom().getId());
        return dto;
    }
}
