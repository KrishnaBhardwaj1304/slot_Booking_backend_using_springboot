package live.booking.bookingEvents.Controller;

import live.booking.bookingEvents.model.Event;
import live.booking.bookingEvents.model.Booking;
import live.booking.bookingEvents.service.EventBookingService;
import org.springframework.web.bind.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventBookingService eventBookingService;

    public EventController (EventBookingService eventBookingService){
        this.eventBookingService = eventBookingService;
    }
    @PostMapping
    public Event createEvent(@RequestBody Event event){
        return eventBookingService.createEvent(event);
    }
    
    @GetMapping
    public List<Event> getAllEvent(){
        return eventBookingService.getAllEvents();
    }
    
}
