package live.booking.bookingEvents.reposiory;

import live.booking.bookingEvents.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking , Long>{

    List<Booking> findByEventId(Long eventId);
    
}
