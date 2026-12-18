package live.booking.bookingEvents.service;

import live.booking.bookingEvents.model.Event;
import live.booking.bookingEvents.model.Booking;
import live.booking.bookingEvents.reposiory.BookingRepository;
import live.booking.bookingEvents.reposiory.EventRepository;
import org.springframework.stereotype.Service;
import java.util.List;


public class EventBookingService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    public EventBookingService(EventRepository eventRepository , BookingRepository bookingRepository){
        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

        public Event createEvent(Event event){
            event.setSeatsAvailable(event.getTotalSeats());
            return eventRepository.save(event);
        }

        public List<Event> getAllEvents(){
            return eventRepository.findAll();
    }

    public Booking createBooking(Long eventId , String attendeeName , int seatsBooked){
        Event event = eventRepository.findById(eventId).
                orElseThrow(() -> new RuntimeException("Event not Found With id = "+ eventId));

                if(seatsBooked <= 0){
                    throw new RuntimeException("Seats Booked for the Event are not Valid");
                }

                if(seatsBooked < event.getSeatsAvailable()){
                    throw new RuntimeException("Not enough seats available");
                }
                event.setSeatsAvailable(event.getTotalSeats() - seatsBooked);
                eventRepository.save(event);

                Booking booking = new Booking(eventId , attendeeName , seatsBooked , "Confirmed");
                return bookingRepository.save(booking);
            }
                public List<Booking> getBookingsByEvents(Long eventId){
                return bookingRepository.findByEventId(eventId);

            }




    
}
