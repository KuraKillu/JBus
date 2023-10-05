package SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.sql.Timestamp;

public class Invoice extends Serializable
{
    public enum BusRating{
        NONE,
        NEUTRAL,
        GOOD,
        BAD;
    }
    
    public enum PaymentStatus{
        FAILED,
        WAITING,
        SUCCESS;
    }
    
    public Timestamp time;
    public int buyerId, renterId;
    public BusRating rating;
    public PaymentStatus status;
    
    protected Invoice (int id, int buyerId, int renterId){
        super (id);
        this.buyerId = buyerId;
        this.renterId = renterId;
        this.rating = BusRating.NONE;
        this.status = PaymentStatus.WAITING;
        
        long now = System.currentTimeMillis();
        Timestamp waktuSekarang = new Timestamp(now);
        this.time = waktuSekarang;
    }
    
    public Invoice (int id, Account buyer, Renter renter){
        super (id);
        this.buyerId = buyer.id;
        this.renterId = renter.id;
        this.rating = BusRating.NONE;
        this.status = PaymentStatus.WAITING;
        
        long now = System.currentTimeMillis();
        Timestamp waktuSekarang = new Timestamp(now);
        this.time = waktuSekarang;
    }
    
    public String toString(){
        return this.time + " " + this.buyerId + " " + this.renterId + " " + this.rating +
        " " + this.status;
    }
}
