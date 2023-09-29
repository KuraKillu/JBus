package SuryaDharmasaputraSoerosoJBusIO;
import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Payment extends Invoice{
    private int busId;
    public Calendar departureDate; 
    public String busSeat;
    
    public Payment (int id, int buyerId, int renterId, int busId, String busSeat){
        super (id, buyerId, renterId);
        this.busId = busId;
        this.departureDate = Calendar.getInstance();
        departureDate.add(Calendar.DATE, 2);
        this.busSeat = busSeat;
    }
    
   public Payment (int id, Account buyer, Renter renter, int busId, String busSeat){
        super (id, buyer, renter);
        this.busId = busId;
        this.departureDate = Calendar.getInstance();
        departureDate.add(Calendar.DATE, 2);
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
        return "ID Bus: " + this.busId + " Tanggal Keberangkatan: " + this.departureDate + 
         " Nomor Kursi: " + this.busSeat;
    }
    
    public String getTime (){
        SimpleDateFormat penanggalan = new SimpleDateFormat("MM dd, yyyy k:m:s");
        return penanggalan.format(departureDate.getTime());
    }
}
