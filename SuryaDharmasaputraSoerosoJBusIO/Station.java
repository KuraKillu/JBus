package SuryaDharmasaputraSoerosoJBusIO;

public class Station extends Serializable
{
    public City city;
    public String stationName;
    
    public Station (int id, String stationName, City city){
        super(id);
        this.city = city;
        this.stationName = stationName;
    }
    
    public String print(){
        return this.city + " " + this.stationName;
    }
}
