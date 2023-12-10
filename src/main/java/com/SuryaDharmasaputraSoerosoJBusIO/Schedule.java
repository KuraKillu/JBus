package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.sql.Timestamp;
import java.text.*;

/**
 * The Schedule class represents a schedule with departure time and seat availability.
 */
public class Schedule {
    /**The departure schedule timestamp. */
    public Timestamp departureSchedule;

    /** The departure schedule timestamp. */
    public Map<String, Boolean> seatAvailability;

    /**
     * Constructs a Schedule object with a specified departure schedule and number of seats.
     *
     * @param departureSchedule The timestamp for the departure schedule.
     * @param numberOfSeats The total number of seats.
     */
    public Schedule (Timestamp departureSchedule, int numberOfSeats){
        this.departureSchedule = departureSchedule;
        initializeSeatAvailability (numberOfSeats);
    }

    /**
     * Initializes the seat availability map based on the total number of seats.
     *
     * @param numberOfSeats The total number of seats.
     */
    private void initializeSeatAvailability (int numberOfSeats){
        seatAvailability = new LinkedHashMap<String, Boolean>();
        for(int seatNumber = 1; seatNumber <= numberOfSeats; seatNumber++){
            String sn = seatNumber < 10 ? "0"+seatNumber : ""+ seatNumber;
            seatAvailability.put ("IO" + sn, true);
        }
    }

    /**
     * Checks if a single seat is available.
     *
     * @param seat The seat to check availability for
     * @return True if the seat is available, otherwise false
     */
    public boolean isSeatAvailable(String seat){
        if (this.seatAvailability.containsKey(seat)){
            if (this.seatAvailability.get(seat)){
                return true;
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }

    /**
     * Checks if any seat in the provided list is available.
     *
     * @param lists The list of seats to check availability for
     * @return True if any seat in the list is available, otherwise false
     */
    public boolean isSeatAvailable(List<String> lists){
        for(String seat : lists){
            if (seatAvailability.containsKey(seat)){
                return this.seatAvailability.get(seat);
            }
        }
        return false;
    }

    /**
     * Books a single seat, marking it as unavailable.
     *
     * @param seat The seat to book
     */
    public void bookSeat(String seat){
        this.seatAvailability.replace(seat, false);
    }

    /**
     * Books multiple seats, marking them as unavailable.
     *
     * @param lists The list of seats to book
     */
    public void bookSeat(List<String> lists){
        for(String seat: lists){
            this.seatAvailability.replace(seat, false);
        }
    }

    /**
     * Returns a formatted string representing the departure schedule and seat occupancy details.
     *
     * @return A formatted string containing schedule information and seat occupancy
     */
    public String toString(){
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        String formattedDate = dateFormat.format(this.departureSchedule.getTime());

        Predicate<Map.Entry<String, Boolean>> check = (val) -> !val.getValue();
        int TotalSeat = seatAvailability.entrySet().size();
        int seatOccupied = Algorithm.count(seatAvailability.entrySet(), check);

        return "Schedule    :" + formattedDate + "/nOccupied    :" + seatOccupied + "/" + TotalSeat;
    }

    /**
     * Prints the departure schedule and seat availability status for each seat.
     */
    public void printSchedule(){
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM d, yyyy HH:mm:ss");
        String formattedDepartureSchedule = dateFormat.format(this.departureSchedule.getTime());
        
        // Print tanggal keberangkatan
        System.out.println("Tanggal keberangkatan: " + formattedDepartureSchedule);
        
        // Print daftar kursi dan ketersediaan kursinya
        System.out.println("Daftar kursi dan ketersediaan kursinya: ");
        
        // Create a list of seats and sort them numericall
        int maxSeatsPerRow = 4; // Assuming there are 4 seats per row
        int currentSeat = 1;

        for (String seat : this.seatAvailability.keySet()) {
            String symbol = this.seatAvailability.get(seat)? "O" : "X";
            System.out.print(seat + " : " + symbol + "\t");
            if (currentSeat % maxSeatsPerRow == 0) {
                System.out.println();
            }
            currentSeat++;
        }
        System.out.println("\n");
    }
}