package live.booking.bookingEvents.model;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;

@Entity
@Table(name = "events")

public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String venue;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private int seatsAvailable;

    @Column(nullable = false)
    private int totalSeats;

    protected Event(){

    }

    public Event(String venue , String title , int seatsAvailable , int totalSeats){
        
        this.venue = venue;
        this.title = title;
        this.seatsAvailable = seatsAvailable;
        this.totalSeats = totalSeats;
    }
    

    public Long getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getVenue(){
        return venue;
    }
    public int getSeatsAvailable(){
        return seatsAvailable;
    }
    public int getTotalSeats(){
        return totalSeats;
    }

    public void setId(Long id){
        this.id = id;
    }
    public void setTitle(String title){
        this.title = title;
    }
    public void setVenue(String venue){
        this.venue = venue;
    }
    public void setSeatsAvailable(int seatsAvailable){
        this.seatsAvailable = seatsAvailable;
    }
    public void setTotalSeats(int totalSeats){
        this.totalSeats = totalSeats;
    }

}
