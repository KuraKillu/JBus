package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.sql.Timestamp;
import java.text.*;


public class Schedule
{
    public Timestamp departureSchedule;
    public Map<String, Boolean> seatAvailability;

    public Schedule (Timestamp departureSchedule, int numberOfSeats){
        this.departureSchedule = departureSchedule;
        initializeSeatAvailability (numberOfSeats);
    }
    
    private void initializeSeatAvailability (int numberOfSeats){
        seatAvailability = new LinkedHashMap<String, Boolean>();
        for(int seatNumber = 1; seatNumber <= numberOfSeats; seatNumber++){
            String sn = seatNumber < 10 ? "0"+seatNumber : ""+ seatNumber;
            seatAvailability.put ("IO" + sn, true);
        }
    }
    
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

    public boolean isSeatAvailable(List<String> lists){
        for(String seat : lists){
            if (seatAvailability.containsKey(seat)){
                return this.seatAvailability.get(seat);
            }
        }
        return false;
    }

    public void bookSeat(String seat){
        this.seatAvailability.replace(seat, false);
    }

    public void bookSeat(List<String> lists){
        for(String seat: lists){
            this.seatAvailability.replace(seat, false);
        }
    }

    public String toString(){
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
        String formattedDate = dateFormat.format(this.departureSchedule.getTime());

        Predicate<Map.Entry<String, Boolean>> check = (val) -> !val.getValue();
        int TotalSeat = seatAvailability.entrySet().size();
        int seatOccupied = Algorithm.count(seatAvailability.entrySet(), check);

        return "Schedule    :" + formattedDate + "/nOccupied    :" + seatOccupied + "/" + TotalSeat;
    }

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
