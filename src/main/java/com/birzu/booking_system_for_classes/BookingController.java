package com.birzu.booking_system_for_classes;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")

public class BookingController
{
    private final BookingService bookingService;

    public  BookingController(BookingService bookingService)
    {
        this.bookingService = bookingService;
    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking)
    {
        return bookingService.createBooking(booking);
    }

    @GetMapping
    public List<Booking> getAllBookings()
    {
        return this.bookingService.getAllBookings();
    }

}
