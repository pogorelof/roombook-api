package kz.pgrlv.roombook_api.booking;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import kz.pgrlv.roombook_api.room.Room;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "employee_name", nullable = false, length = 50)
    private String employeeName;

    @Size(max = 254)
    @NotNull
    @Email
    @Column(name = "employee_email", nullable = false, length = 254)
    private String employeeEmail;

    @NotNull
    @Column(name = "starts_at", nullable = false)
    private OffsetDateTime startsAt;

    @NotNull
    @Future
    @Column(name = "ends_at", nullable = false)
    private OffsetDateTime endsAt;

    @NotNull
    @Positive
    @Column(name = "participant_count", nullable = false)
    private Integer participantCount;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private BookingStatus status = BookingStatus.ACTIVE;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;
}
