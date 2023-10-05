package SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.text.SimpleDateFormat;
import java.sql.*;

public class Payment extends Invoice{
    private int busId;
    public Timestamp departureDate; 
    public String busSeat;
    
    public Payment (int id, int buyerId, int renterId, int busId, String busSeat, Timestamp departureDate){
        super (id, buyerId, renterId);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeat = busSeat;
    }
    
   public Payment (int id, Account buyer, Renter renter, int busId, String busSeat, Timestamp departureDate){
        super (id, buyer, renter);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeat = busSeat;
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
         " Nomor Kursi: " + this.busSeat;
    }
    
    public String getTime (){
        SimpleDateFormat penanggalan = new SimpleDateFormat("MMMM dd, yyyy k:m:s");
        return penanggalan.format(departureDate.getTime());
    }
    
    public static boolean isAvailable(Timestamp departureSchedule, String seat, Bus bus){
        for (Schedule jadwal : bus.schedules){
            if(jadwal.departureSchedule.equals(departureSchedule) && jadwal.isSeatAvailable(seat)){
                return true;
            }
        }
        return false;
    }
    
    public static boolean makeBooking(Timestamp departureSchedule, String seat, Bus bus){
        if (isAvailable (departureSchedule, seat, bus) == true){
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
