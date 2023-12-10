package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

/**
 * Represents a station with its associated city and address information.
 */
public class Station extends Serializable
{
    /** The city where the station is located. */
    public City city;

    /** The name of the station and address */
    public String stationName, address;

    /**
     * Constructor for creating a Station object.
     *
     * @param stationName The name of the station
     * @param city The city where the station is located
     * @param address The address of the station
     */
    public Station (String stationName, City city, String address){
        this.city = city;
        this.stationName = stationName;
        this.address = address;
    }

    /**
     * Returns a string representation of the Station object.
     *
     * @return A string containing station name, city, and address information
     */
    public String toString(){
        return "\n>Nama Stasiun: " + this.stationName + "\n>City: " + this.city 
        + "\n>Alamat: " + this.address;
    }
}
