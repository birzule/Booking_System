package com.birzu.booking_system_for_classes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")

public class RoomController
{
    private final RoomService roomService;

    public RoomController(RoomService roomService)
    {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Room> getAllRooms()
    {
        return this.roomService.getAllRooms();
    }

    @PostMapping
    public Room createRoom(@RequestBody Room room)
    {
        return roomService.createRoom(room);
    }

    @GetMapping("/{id}")
    public Room getRoom(@PathVariable Long id)
    {
        return roomService.findRoomById(id);
    }
}
