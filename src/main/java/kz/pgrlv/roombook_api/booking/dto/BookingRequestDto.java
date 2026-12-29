package kz.pgrlv.roombook_api.booking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import kz.pgrlv.roombook_api.booking.BookingStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class BookingRequestDto {

    @NotNull
    private String employeeName;
    @NotNull
    private String employeeEmail;
    @NotNull
    private OffsetDateTime startsAt;
    @NotNull
    @Future
    private OffsetDateTime endsAt;
    @NotNull
    @Positive
    private Integer participantCount;
    @NotNull
    private BookingStatus status;
    @NotNull
    private Integer roomId;
}
