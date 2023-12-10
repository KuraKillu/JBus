package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.*;
import java.sql.*;

/**
 * The Bus class represents a bus entity with various properties and schedules.
 */
public class Bus extends Serializable {
    public int capacity, accountId;
    public List<Facility> facilities;
    public String name;
    public Price price;
    public Station departure, arrival;
    public BusType busType;
    public List<Schedule> schedules;

    /**
     * Constructs a Bus object with specified details.
     *
     * @param name      The name of the bus.
     * @param facility  The list of facilities available on the bus.
     * @param price     The price configuration for the bus.
     * @param capacity  The capacity of the bus.
     * @param busType   The type of the bus.
     * @param departure The departure station.
     * @param arrival   The arrival station.
     */
    public Bus(String name, List<Facility> facility, Price price, int capacity, BusType busType,
               Station departure, Station arrival) {
        this.name = name;
        this.capacity = capacity;
        this.facilities = facility;
        this.price = price;
        this.busType = busType;
        this.departure = departure;
        this.arrival = arrival;
        ArrayList<Schedule> jadwal = new ArrayList<>();
        this.schedules = jadwal;
    }

    /**
     * Provides a string representation of the Bus object.
     *
     * @return A string representation displaying bus details.
     */
    public String toString() {
        return "Nama: " + this.name + "\nFasilitas: " + this.facilities + "\nHarga: " + this.price + "\nkapasitas: " + this.capacity + "\nTipe Bus: " + this.busType + "\nKota: " +
                "\nKeberangkatan: " + this.departure + "\nKedatangan: " + this.arrival + "\n";
    }

    /**
     * Reads bus information from content.
     *
     * @param content The content to read bus information from.
     * @return True if reading is successful, false otherwise.
     */
    public boolean read(String content) {
        return true;
    }

    /**
     * Writes bus information.
     *
     * @return The written object.
     */
    public Object write() {
        return 0;
    }

    /**
     * Adds a schedule for the bus.
     *
     * @param schedule The timestamp for the schedule.
     * @throws IllegalStateException    If the schedule already exists.
     * @throws IllegalArgumentException If an invalid argument is provided.
     */
    public void addSchedule(Timestamp schedule) throws IllegalStateException {
        for (Schedule tanggal : schedules) {
            if (tanggal.departureSchedule.equals(schedule)) {
                throw new IllegalArgumentException("Jadwal sudah ada, silahkan pilih jadwal lain");
            }
        }
        Schedule jadwal = new Schedule(schedule, this.capacity);
        this.schedules.add(jadwal);
    }
}