package kz.pgrlv.roombook_api.room;

import kz.pgrlv.roombook_api.room.dto.RoomDto;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@AllArgsConstructor
public class RoomController {

    private RoomService roomService;

    @PostMapping
    Room createRoom(@RequestBody Room room){
        return roomService.createRoom(room);
    }

    @GetMapping
    List<RoomDto> allRooms(){
        return roomService.getAllRooms();
    }

    @GetMapping("/{id}")
    RoomDto roomById(@PathVariable Integer id){
        return roomService.getRoomById(id);
    }

    @DeleteMapping("/{id}")
    void deleteById(@PathVariable Integer id){
        roomService.deleteRoomById(id);
    }

    @PutMapping("/{id}")
    RoomDto updateRoom(@PathVariable Integer id, @RequestBody RoomDto updatedRoom){
        return roomService.updateRoom(id, updatedRoom);
    }
}
