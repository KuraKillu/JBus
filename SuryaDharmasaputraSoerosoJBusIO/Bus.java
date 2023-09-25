package SuryaDharmasaputraSoerosoJBusIO;

public class Bus extends Serializable
{
    public int capacity;
    public Facility facility;
    public String name;
    public Price price;
    public Station departure, arrival;
    public BusType busType;
    public City city;
    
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
    }
    
    public String toString(){
        return " Nama: " + this.name + " Fasilitas: " + this.facility + " Harga: " + this.price 
        + " kapasitas: " + this.capacity + " Tipe Bus: " + this.busType + " Kota: " + this.city + 
        " Keberangkatan: " + this.departure.stationName + " Kedatangan: " + this.arrival.stationName;
    }
}