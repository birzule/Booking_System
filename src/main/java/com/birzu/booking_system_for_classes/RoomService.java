package com.birzu.booking_system_for_classes;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomService
{
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository)
    {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms()
    {
        return roomRepository.findAll();
    }

    public Room createRoom(Room room)
    {
        return roomRepository.save(room);
    }

    public Room findRoomById(Long id)
    {
        return roomRepository.findById(id).orElse(null);
    }
}
