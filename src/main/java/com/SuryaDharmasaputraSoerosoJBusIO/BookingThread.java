package com.SuryaDharmasaputraSoerosoJBusIO;

import java.sql.Timestamp;

/**
 * The BookingThread class represents a thread responsible for making bookings for a bus.
 */
public class BookingThread extends Thread {
    private Bus bus;
    private Timestamp timestamp;

    /**
     * Constructs a BookingThread with a specified name, bus, and timestamp for booking.
     *
     * @param name      The name of the thread.
     * @param bus       The bus instance for booking.
     * @param timestamp The timestamp for the booking.
     */
    public BookingThread(String name, Bus bus, Timestamp timestamp) {
        super(name);
        this.bus = bus;
        this.timestamp = timestamp;
        this.start();
    }

    /**
     * The run method executed by the thread when started.
     * It attempts to make a booking using Payment.makeBooking method in a synchronized manner.
     */
    public void run() {
        System.out.println(getName() + " ID : " + getId() + " is " + getState());
        synchronized (bus) {
            if (Payment.makeBooking(timestamp, "IO01", bus)) {
                System.out.println("Thread " + getId() + " Berhasil");
            } else {
                System.out.println("Thread " + getId() + " Gagal");
            }
        }
    }
}