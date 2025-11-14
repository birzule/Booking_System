package com.birzu.booking_system_for_classes;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService
{
    private final AppUserRepository appUserRepository;
    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(AppUserRepository appUserRepository,
                          BookingRepository bookingRepository,
                          RoomRepository roomRepository)
    {
        this.appUserRepository = appUserRepository;
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public Booking createBooking(Booking newbBooking)
    {
        Long roomId = newbBooking.getRoom().getId();
        LocalDateTime startTime = newbBooking.getStartTime();
        LocalDateTime endTime = newbBooking.getEndTime();
        List<Booking> overlappingBooks = bookingRepository.findOverlappingBookings(roomId, startTime, endTime);
        if(overlappingBooks.isEmpty())
        {
            return bookingRepository.save(newbBooking);
        }
        else
        {
            throw new IllegalStateException("The class is already reserved. Please try another time");
        }
    }

    public List<Booking> getAllBookings()
    {
        return bookingRepository.findAll();
    }

}
