package SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Renter extends Serializable{
    
    public String address, companyName;
    public int phoneNumber;
    private final String REGEX_NAME = "^([A-Z])([a-zA-Z0-9_]{3,19})";
    private final String REGEX_PHONE = "[0-9]{9,12}";
    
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

    public boolean validate(){
        Pattern namePattern = Pattern.compile(REGEX_NAME);
        Pattern numberPattern = Pattern.compile(REGEX_PHONE);

        Matcher nameFound = namePattern.matcher(Integer.toString(phoneNumber));
        Matcher numberFound = numberPattern.matcher(companyName);

        boolean name = nameFound.find();
        boolean number = numberFound.find();

        return name && number;
    }

}