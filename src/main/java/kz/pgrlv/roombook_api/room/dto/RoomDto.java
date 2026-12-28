package kz.pgrlv.roombook_api.room.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RoomDto {

    private String name;
    private Integer capacity;
    private String status;
}
