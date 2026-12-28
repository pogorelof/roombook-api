package kz.pgrlv.roombook_api.booking.dto;

import kz.pgrlv.roombook_api.booking.BookingStatus;
import kz.pgrlv.roombook_api.room.Room;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class BookingDto {

    private String employeeName;
    private String employeeEmail;
    private OffsetDateTime startsAt;
    private OffsetDateTime endsAt;
    private Integer participantCount;
    private BookingStatus status;
    private Integer roomId;
}
