package com.SuryaDharmasaputraSoerosoJBusIO;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * The Renter class represents a renter entity with associated details like address, company name, and phone number.
 */
public class Renter extends Serializable {
    /**
     * The address of the renter.
     */
    public String address;

    /**
     * The name of the company associated with the renter.
     */
    public String companyName;

    /**
     * The phone number of the renter.
     */
    public String phoneNumber;

    /**
     * The regular expression pattern for a valid name.
     */
    private final static String REGEX_NAME = "^([A-Z])([a-zA-Z0-9_]{3,19})";

    /**
     * The regular expression pattern for a valid phone number.
     */
    private final static String REGEX_PHONE = "[0-9]{9,12}";

    /**
     * Constructs a Renter object with the provided company name.
     *
     * @param companyName The name of the company associated with the renter.
     */
    public Renter(String companyName) {
        this.companyName = companyName;
        phoneNumber = "";
        address = "";
    }

    /**
     * Constructs a Renter object with the provided company name and phone number.
     *
     * @param companyName The name of the company associated with the renter.
     * @param phoneNumber The phone number of the renter.
     */
    public Renter(String companyName, String phoneNumber) {
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = "";
    }

    /**
     * Constructs a Renter object with the provided company name, phone number, and address.
     *
     * @param companyName The name of the company associated with the renter.
     * @param phoneNumber The phone number of the renter.
     * @param address     The address of the renter.
     */
    public Renter(String companyName, String phoneNumber, String address) {
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    /**
     * Validates the renter's phone number and company name based on predefined regular expressions.
     *
     * @return True if both phone number and company name match the defined patterns, otherwise false.
     */
    public boolean validate() {
        Pattern namePattern = Pattern.compile(REGEX_NAME);
        Pattern numberPattern = Pattern.compile(REGEX_PHONE);

        Matcher nameFound = namePattern.matcher(phoneNumber);
        Matcher numberFound = numberPattern.matcher(companyName);

        boolean name = nameFound.find();
        boolean number = numberFound.find();

        return name && number;
    }
}