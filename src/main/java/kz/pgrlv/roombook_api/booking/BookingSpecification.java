package kz.pgrlv.roombook_api.booking;

import org.springframework.data.jpa.domain.Specification;

import java.time.OffsetDateTime;

public class BookingSpecification {

    public static Specification<Booking> byRoomId(Integer id){
        return (root, query, cb) ->
                cb.equal(root.get("room").get("id"), id);
    }

    public static Specification<Booking> byStatus(BookingStatus status){
        return (root, query, cb) ->
                cb.equal(root.get("status"), status);
    }

    public static Specification<Booking> intersection(OffsetDateTime start, OffsetDateTime end){
        return (root, query, cb) ->
                cb.and(
                        cb.lessThan(root.get("startsAt"), end),
                        cb.greaterThan(root.get("endsAt"), start)
                );
    }
}
