package kz.pgrlv.roombook_api.room;

import jakarta.persistence.EntityNotFoundException;
import kz.pgrlv.roombook_api.room.dto.RoomDto;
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
                .orElseThrow(() -> new EntityNotFoundException("Entity with " + id + " not found!"));
    }

    public void deleteRoomById(Integer id) {
        roomRepository.deleteById(id);
    }

    public RoomDto updateRoom(Integer id, RoomDto updatedRoom) {
        return null;
    }
}
