package SuryaDharmasaputraSoerosoJBusIO;

public class Renter extends Serializable{
    
    public String address, companyName;
    public int phoneNumber;
    
    public Renter(int id, String companyName){
        super (id);
        this.companyName = companyName;
        phoneNumber = 0;
        address = "";
    }
    
    public Renter (int id, String companyName, String address){
        super (id);
        this.companyName = companyName;
        this.address = address;
        phoneNumber = 0;
    }
    
    public Renter (int id, String companyName, int phoneNumber){
        super (id);
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        address = "";
    }
    
    public Renter (int id, String companyName, int phoneNumber, String address){
        super (id);
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}