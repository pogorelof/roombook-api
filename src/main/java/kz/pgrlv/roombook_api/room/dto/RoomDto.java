package kz.pgrlv.roombook_api.room.dto;

import kz.pgrlv.roombook_api.room.RoomStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomDto {

    private Integer id;
    private String name;
    private Integer capacity;
    private RoomStatus status;
}
