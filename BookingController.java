package live.booking.bookingEvents.Controller;

import live.booking.bookingEvents.model.Booking;
import live.booking.bookingEvents.service.EventBookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


    @RestController
    @RequestMapping("/api/booking")
    public class BookingController{

        private final EventBookingService eventBookingService ;

        public BookingController(EventBookingService eventBookingService){
            this.eventBookingService = eventBookingService;
        }

        @PostMapping
        public Booking createBooking(@RequestParam Long eventId,
                                     @RequestParam String attendeeName,
                                     @RequestParam int seatsBooked){
                                     return eventBookingService.createBooking(eventId , attendeeName , seatsBooked);
                                     }

        @GetMapping("/event/{eventId}")
        public List<Booking> getBookingsByEvent(@PathVariable Long eventId){
            return eventBookingService.getBookingsByEvents(eventId);
        } 
    }

    

