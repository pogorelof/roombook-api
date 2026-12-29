package kz.pgrlv.roombook_api.booking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;

@Repository
public interface BookingRepository extends
        JpaRepository<Booking, Integer>,
        JpaSpecificationExecutor<Booking>
{

    @Query("""
            select case when count(b) > 0 then true else false end
                        from Booking b
            where b.room.id = :roomId and
            b.startsAt < :end and
            b.endsAt > :start and
            b.status = :status
            """)
    boolean existsOverlappingBooking(
            @Param("roomId") Integer roomId,
            @Param("start") OffsetDateTime start,
            @Param("end") OffsetDateTime end,
            @Param("status") BookingStatus status
    );
}
