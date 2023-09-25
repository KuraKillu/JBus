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
    
    public String print(){
        return " Nama Stasiun: " + this.stationName + "City: " + this.city + " Alamat: " + this.address;
    }
}
