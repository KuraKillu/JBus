package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.*;
import java.text.SimpleDateFormat;
import java.sql.*;

/**
 * The Payment class represents a transaction involving bus payments.
 */
public class Payment extends Invoice {
    private int busId;
    public Timestamp departureDate;
    public List<String> busSeats;

    /**
     * Constructs a Payment object with buyer and renter IDs, bus ID, bus seats, and departure date.
     *
     * @param buyerId       The ID of the buyer.
     * @param renterId      The ID of the renter.
     * @param busId         The ID of the bus.
     * @param busSeats      The list of bus seats.
     * @param departureDate The timestamp of departure date.
     */
    public Payment(int buyerId, int renterId, int busId, List<String> busSeats, Timestamp departureDate) {
        super(buyerId, renterId);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeats = busSeats;
    }

    /**
     * Constructs a Payment object with buyer account, renter, bus ID, bus seats, and departure date.
     *
     * @param buyer         The buyer account instance.
     * @param renter        The renter instance.
     * @param busId         The ID of the bus.
     * @param busSeats      The list of bus seats.
     * @param departureDate The timestamp of departure date.
     */
    public Payment(Account buyer, Renter renter, int busId, List<String> busSeats, Timestamp departureDate) {
        super(buyer, renter);
        this.busId = busId;
        this.departureDate = departureDate;
        this.busSeats = busSeats;
    }

    /**
     * Retrieves the bus ID associated with the payment.
     *
     * @return The bus ID.
     */
    public int getBusId() {
        return busId;
    }

    /**
     * Retrieves the departure information including bus ID, departure date, and bus seats.
     *
     * @return A string containing departure information.
     */
    public String getDepartureInfo() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy k:m:s");
        return "ID Bus: " + this.busId + " Tanggal Keberangkatan: " + dateFormat.format(departureDate.getTime()) +
                " Nomor Kursi: " + this.busSeats;
    }

    /**
     * Retrieves the formatted departure time.
     *
     * @return A string containing the formatted departure time.
     */
    public String getTime() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMM dd, yyyy k:m:s");
        return dateFormat.format(departureDate.getTime());
    }

    /**
     * Checks for the availability of a specific seat on a particular departure schedule for a given bus.
     *
     * @param departureDate The timestamp of the departure schedule.
     * @param seat          The seat number to check for availability.
     * @param bus           The bus for which availability is being checked.
     * @return The Schedule object if the seat is available, otherwise null.
     */
    public static Schedule availableSchedule(Timestamp departureDate, String seat, Bus bus) {
        for (Schedule schedule : bus.schedules) {
            if (departureDate.equals(schedule.departureSchedule) && schedule.isSeatAvailable(seat)) {
                return schedule;
            }
        }
        return null;
    }

    /**
     * Checks for the availability of a list of seats on a particular departure schedule for a given bus.
     *
     * @param departureDate The timestamp of the departure schedule.
     * @param seat          The list of seat numbers to check for availability.
     * @param bus           The bus for which availability is being checked.
     * @return The Schedule object if the seats are available, otherwise null.
     */
    public static Schedule availableSchedule(Timestamp departureDate, List<String> seat, Bus bus) {
        for (Schedule schedule : bus.schedules) {
            if (departureDate.equals(schedule.departureSchedule) && schedule.isSeatAvailable(seat)) {
                return schedule;
            }
        }
        return null;
    }

    /**
     * Makes a booking for a single seat on a specific departure schedule of a given bus.
     *
     * @param departureSchedule The timestamp of the departure schedule.
     * @param seat              The seat number to book.
     * @param bus               The bus on which the seat booking is being attempted.
     * @return True if the booking is successful, otherwise false.
     */
    public static boolean makeBooking(Timestamp departureSchedule, String seat, Bus bus) {
        if (availableSchedule(departureSchedule, seat, bus) != null) {
            for (Schedule jadwal : bus.schedules) {
                if (jadwal.isSeatAvailable(seat) && jadwal.departureSchedule.equals(departureSchedule)) {
                    jadwal.bookSeat(seat);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Makes a booking for a list of seats on a specific departure schedule of a given bus.
     *
     * @param departureSchedule The timestamp of the departure schedule.
     * @param seat              The list of seat numbers to book.
     * @param bus               The bus on which the seat booking is being attempted.
     * @return True if the booking is successful, otherwise false.
     */
    public static boolean makeBooking(Timestamp departureSchedule, List<String> seat, Bus bus) {
        if (availableSchedule(departureSchedule, seat, bus) != null) {
            for (Schedule jadwal : bus.schedules) {
                if (jadwal.isSeatAvailable(seat) && jadwal.departureSchedule.equals(departureSchedule)) {
                    jadwal.bookSeat(seat);
                    return true;
                }
            }
        }
        return false;
    }
}