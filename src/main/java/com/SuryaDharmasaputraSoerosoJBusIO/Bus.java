package com.SuryaDharmasaputraSoerosoJBusIO;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.*;
import java.sql.*;

public class Bus extends Serializable {
    public int capacity;
    public Facility facility;
    public String name;
    public Price price;
    public Station departure, arrival;
    public BusType busType;
    public City city;
    public List<Schedule> schedules;

    public Bus(String name, Facility facility, Price price, int capacity, BusType busType,
               City city, Station departure, Station arrival) {
        this.name = name;
        this.capacity = capacity;
        this.facility = facility;
        this.price = price;
        this.busType = busType;
        this.city = city;
        this.departure = departure;
        this.arrival = arrival;
        ArrayList<Schedule> jadwal = new ArrayList<>();
        this.schedules = jadwal;
    }

    public String toString() {
        return "Nama: " + this.name + "\nFasilitas: " + this.facility + "\nHarga: " + this.price + "\nkapasitas: " + this.capacity + "\nTipe Bus: " + this.busType + "\nKota: " + this.city +
                "\nKeberangkatan: " + this.departure + "\nKedatangan: " + this.arrival +"\n";
    }

    public boolean read(String content) {
        return true;
    }

    public Object write() {
        return 0;
    }

    public void addSchedule(Timestamp schedule) throws IllegalStateException {
        for (Schedule tanggal : schedules) {
            if (tanggal.departureSchedule.equals(schedule)) {
                throw new IllegalArgumentException ("Jadwal sudah ada, silahkan pilih jadwal lain");
            }
        }
        Schedule jadwal = new Schedule(schedule, this.capacity);
        this.schedules.add(jadwal);
    }
}