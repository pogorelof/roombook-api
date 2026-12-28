package kz.pgrlv.roombook_api.booking;

import kz.pgrlv.roombook_api.booking.dto.BookingDto;
import kz.pgrlv.roombook_api.room.Room;
import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public Booking toEntity(BookingDto dto){
        Booking booking = new Booking();
        booking.setEmployeeName(dto.getEmployeeName());
        booking.setEmployeeEmail(dto.getEmployeeEmail());
        booking.setStartsAt(dto.getStartsAt());
        booking.setEndsAt(dto.getEndsAt());
        booking.setParticipantCount(dto.getParticipantCount());
        return booking;
    }

    public Booking toEntity(BookingDto dto, Room room){
        Booking booking = toEntity(dto);
        booking.setRoom(room);
        return booking;
    }

    public BookingDto toDto(Booking booking){
        BookingDto dto = new BookingDto();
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
