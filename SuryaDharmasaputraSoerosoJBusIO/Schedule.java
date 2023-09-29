package SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;

public class Schedule
{
    public Calendar departureSchedule;
    public Map<String, Boolean> SeatAvailability;
    
    public Schedule (Calendar departureSchedule, int numberOfSeats){
        this.departureSchedule = departureSchedule;
        initializeSeatAvailability (numberOfSeats);
    }
    
    private void initializeSeatAvailability (int numberOfSeats){
        LinkedHashMap <String, Boolean> SeatAvailability = new LinkedHashMap<>();
        
        for(int seatNumber = 1; seatNumber <= numberOfSeats; seatNumber++){
            SeatAvailability.put ("IO" + seatNumber, true);
        }
        
        this.SeatAvailability = SeatAvailability;
    }
}
