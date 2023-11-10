package com.SuryaDharmasaputraSoerosoJBusIO;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Renter extends Serializable {
    
    public String address, companyName;
    public String phoneNumber;
    private final static String REGEX_NAME = "^([A-Z])([a-zA-Z0-9_]{3,19})";
    private final static String REGEX_PHONE = "[0-9]{9,12}";
    
    public Renter(String companyName){
        this.companyName = companyName;
        phoneNumber = "";
        address = "";
    }
    
    public Renter (String companyName, String phoneNumber){
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = "";
    }
    
    public Renter (String companyName, String phoneNumber, String address){
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public boolean validate(){
        Pattern namePattern = Pattern.compile(REGEX_NAME);
        Pattern numberPattern = Pattern.compile(REGEX_PHONE);

        Matcher nameFound = namePattern.matcher(phoneNumber);
        Matcher numberFound = numberPattern.matcher(companyName);

        boolean name = nameFound.find();
        boolean number = numberFound.find();

        return name && number;
    }

}