package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.text.SimpleDateFormat;
import java.sql.*;

public class Payment extends Invoice{
    private int busId;
    public Timestamp departureDate; 
    public List<String> busSeats;
    
    public Payment (int id, int buyerId, int renterId, int busId, List<String>busSeats, Timestamp departureDate){
        super (buyerId, renterId);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeats = busSeats;
    }
    
   public Payment (int id, Account buyer, Renter renter, int busId, List<String> busSeats, Timestamp departureDate){
        super (buyer, renter);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeats = busSeats;
    }
    
    /*public String toString(){
        return "ID Bus: " + this.busId + " Tanggal Keberangkatan: " + this.departureDate + 
        " Nomor Kursi: " + this.busSeat;
    }*/
    
    public int getBusId(){
        return busId;
    }
    
    public String getDepartureInfo (){
        SimpleDateFormat penanggalan = new SimpleDateFormat("MMMM dd, yyyy k:m:s");
        return "ID Bus: " + this.busId + " Tanggal Keberangkatan: " + penanggalan.format(departureDate.getTime()) + 
         " Nomor Kursi: " + this.busSeats;
    }
    
    public String getTime (){
        SimpleDateFormat penanggalan = new SimpleDateFormat("MMMM dd, yyyy k:m:s");
        return penanggalan.format(departureDate.getTime());
    }

    public static Schedule availableSchedule (Timestamp departureDate, String seat, Bus bus){
        for (Schedule schedule : bus.schedules) {
            if (departureDate.equals(schedule.departureSchedule) && schedule.isSeatAvailable(seat)) {
                return schedule;
            }
        }
        return null;
    }

    public static Schedule availableSchedule (Timestamp departureDate, List<String> seat, Bus bus){
        for (Schedule schedule : bus.schedules) {
            if (departureDate.equals(schedule.departureSchedule) && schedule.isSeatAvailable(seat)) {
                return schedule;
            }
        }
        return null;
    }
    
    public static boolean makeBooking(Timestamp departureSchedule, String seat, Bus bus){
        if (availableSchedule (departureSchedule, seat, bus) != null){
            for (Schedule jadwal : bus.schedules){
                if(jadwal.isSeatAvailable(seat) && jadwal.departureSchedule.equals(departureSchedule)) {
                    jadwal.bookSeat(seat);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean makeBooking(Timestamp departureSchedule, List<String> seat, Bus bus){
        if (availableSchedule (departureSchedule, seat, bus) != null){
            for (Schedule jadwal : bus.schedules){
                if(jadwal.isSeatAvailable(seat) && jadwal.departureSchedule.equals(departureSchedule)) {
                    jadwal.bookSeat(seat);
                    return true;
                }
            }
        }
        return false;
    }
}
