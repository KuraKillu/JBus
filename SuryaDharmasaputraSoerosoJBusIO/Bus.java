package SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;

public class Bus extends Serializable implements FileParser
{
    public int capacity;
    public Facility facility;
    public String name;
    public Price price;
    public Station departure, arrival;
    public BusType busType;
    public City city;
    public List<Schedule> schedules;
    
    public Bus(int id, String name, Facility facility, Price price, int capacity, BusType busType,
    City city, Station departure, Station arrival){
        super(id);
        this.name = name;
        this.capacity = capacity;
        this.facility = facility;
        this.price = price;
        this.busType = busType;
        this.city = city;
        this.departure = departure;
        this.arrival = arrival;
        ArrayList<Schedule> jadwal = new ArrayList<>();
        this.schedules = jadwal;
    }
    
    public String toString(){
        return "Nama: " + this.name + "\nFasilitas: " + this.facility 
        + "\nHarga: " + this.price + "\nkapasitas: " + this.capacity 
        + "\nTipe Bus: " + this.busType + "\nKota: " + this.city + 
        "\nKeberangkatan: " + this.departure + "\nKedatangan: " 
        + this.arrival;
    }
    
    public boolean read(String content){
        return true;
    }
    
    public Object write(){
        return 0;
    }
    
    public void addSchedule(Calendar calendar){
        Schedule jadwal = new Schedule(calendar, capacity);
        
        this.schedules.add(jadwal);
    }
    
    public void printSchedule(Schedule schedule){
        System.out.println("Tanggal Keberangkatan: " + schedule.departureSchedule + "\nDaftar kursi dan ketersediaan kursi:"
        + schedule.SeatAvailability);
    }
}