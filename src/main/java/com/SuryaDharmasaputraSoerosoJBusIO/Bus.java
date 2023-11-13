package com.SuryaDharmasaputraSoerosoJBusIO;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.*;
import java.sql.*;

public class Bus extends Serializable {
    public int capacity, accountId;
    public List<Facility> facilities;
    public String name;
    public Price price;
    public Station departure, arrival;
    public BusType busType;
    public List<Schedule> schedules;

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

    public String toString() {
        return "Nama: " + this.name + "\nFasilitas: " + this.facilities + "\nHarga: " + this.price + "\nkapasitas: " + this.capacity + "\nTipe Bus: " + this.busType + "\nKota: " +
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