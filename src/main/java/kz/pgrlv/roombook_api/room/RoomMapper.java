package kz.pgrlv.roombook_api.room;

import kz.pgrlv.roombook_api.room.dto.RoomDto;
import org.springframework.stereotype.Component;

// TODO: заменить на MapStruct
@Component
public class RoomMapper {

    public Room toEntity(RoomDto dto){
        Room room = new Room();
        room.setName(dto.getName());
        room.setCapacity(dto.getCapacity());
        room.setStatus(dto.getStatus());
        return room;
    }

    public RoomDto toDto(Room room){
        RoomDto dto = new RoomDto();
        dto.setName(room.getName());
        dto.setCapacity(room.getCapacity());
        dto.setStatus(room.getStatus());
        return dto;
    }
}
