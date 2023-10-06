package SuryaDharmasaputraSoerosoJBusIO;

public class Renter extends Serializable{
    
    public String address, companyName;
    public int phoneNumber;
    
    public Renter(String companyName){
        this.companyName = companyName;
        phoneNumber = 0;
        address = "";
    }
    
    public Renter (String companyName, String address){
        this.companyName = companyName;
        this.address = address;
        phoneNumber = 0;
    }
    
    public Renter (String companyName, int phoneNumber){
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        address = "";
    }
    
    public Renter (String companyName, int phoneNumber, String address){
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}