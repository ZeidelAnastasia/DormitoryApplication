package org.example.controller;

import org.example.model.Room;
import org.example.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

    private final RoomService roomService = new RoomService();

    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable int id) {
        return roomService.getRoomById(id);
    }

    @GetMapping("/dormitory/{dormitoryId}")
    public List<Room> getRoomsByDormitory(@PathVariable int dormitoryId) {
        return roomService.searchRoomsByDormitoryId(dormitoryId);
    }

    @PostMapping
    public boolean addRoom(@RequestBody Room room) {
        return roomService.addRoom(room);
    }

    @PutMapping
    public boolean updateRoom(@RequestBody Room room) {
        return roomService.updateRoom(room);
    }

    @DeleteMapping("/{id}")
    public boolean deleteRoom(@PathVariable int id) {
        return roomService.deleteRoom(id);
    }
}