package live.booking.bookingEvents.reposiory;

import live.booking.bookingEvents.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EventRepository extends JpaRepository<Event , Long>{
    
}
