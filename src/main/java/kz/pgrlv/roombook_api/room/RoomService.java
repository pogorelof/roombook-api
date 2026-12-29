package kz.pgrlv.roombook_api.room;

import jakarta.persistence.EntityNotFoundException;
import kz.pgrlv.roombook_api.room.dto.RoomDto;
import kz.pgrlv.roombook_api.room.exceptions.RoomNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RoomService {

    private RoomRepository roomRepository;
    private RoomMapper roomMapper;

    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public List<RoomDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(roomMapper::toDto)
                .toList();
    }

    public RoomDto getRoomById(Integer id) {
        return roomRepository.findById(id)
                .stream()
                .map(roomMapper::toDto)
                .findFirst()
                .orElseThrow(() -> new RoomNotFoundException("Entity with " + id + " id not found!"));
    }

    public void deleteRoomById(Integer id) {
        roomRepository.deleteById(id);
    }

    public RoomDto updateRoom(Integer id, RoomDto updatedRoom) {
        Room room = roomRepository.findById(id).orElseThrow(() -> new RoomNotFoundException("Entity with " + id + " id not found!"));
        room.setName(updatedRoom.getName());
        room.setCapacity(updatedRoom.getCapacity());
        room.setStatus(updatedRoom.getStatus());
        roomRepository.save(room);
        return roomMapper.toDto(room);
    }
}
