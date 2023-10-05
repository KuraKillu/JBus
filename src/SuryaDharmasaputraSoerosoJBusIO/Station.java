package SuryaDharmasaputraSoerosoJBusIO;

public class Station extends Serializable
{
    public City city;
    public String stationName, address;
    
    public Station (int id, String stationName, City city, String address){
        super(id);
        this.city = city;
        this.stationName = stationName;
        this.address = address;
    }
    
    public String toString(){
        return "\n>Nama Stasiun: " + this.stationName + "\n>City: " + this.city 
        + "\n>Alamat: " + this.address;
    }
}
