package live.booking.bookingEvents.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long eventId;

    @Column(nullable = false)
    private String attendeeName;

    @Column (nullable = false)
    private int seatsBooked;

    @Column(nullable = false)
    private String status;

    protected Booking(){
    }

    public Booking(Long eventId , String attendeeName , int seatsBooked , String status){
        this.eventId = eventId;
        this.attendeeName = attendeeName;
        this.seatsBooked = seatsBooked;
        this.status = status;

    }

    public Long getId(){
        return id;
    }
    public Long getEventId(){
        return eventId;
    }
    public String getAttendeeName(){
        return attendeeName;
    }
    public int getSeatsBooked(){
        return seatsBooked;
    }
    public String getStatus(){
        return status;
    }



    public void setEventId(Long eventId){
        this.eventId = eventId;
    }
    public void setAttendeeName(String attendeeName){
        this.attendeeName = attendeeName;
    }
    public void setSeatsBooked(int seatsBooked){
        this.seatsBooked = seatsBooked;
    }
    public void setStatus(String status){
        this.status = status;
    }

}