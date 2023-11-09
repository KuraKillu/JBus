package com.SuryaDharmasaputraSoerosoJBusIO;

import java.sql.Timestamp;

public class BookingThread extends Thread{
    private Bus bus;
    private Timestamp timestamp;

    public BookingThread(String name, Bus bus, Timestamp timestamp){
        super(name);
        this.bus = bus;
        this.timestamp = timestamp;
        this.start();
    }

    public void run(){
        System.out.println(getName() + " ID : " + getId() + " is " + getState());
        synchronized(bus) {
            if(Payment.makeBooking(timestamp, "IO01", bus)){
                System.out.println("Thread " + getId() + " Berhasil");
            }else
                System.out.println("Thread " + getId() + " Gagal");
        }
    }
}
