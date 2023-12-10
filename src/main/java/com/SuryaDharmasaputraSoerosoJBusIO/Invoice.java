package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.sql.Timestamp;

/**
 * The Invoice class represents an invoice for a bus transaction.
 */
public class Invoice extends Serializable {
    /**
     * Enumerates the rating options for a bus.
     */
    public enum BusRating {
        NONE,
        NEUTRAL,
        GOOD,
        BAD;
    }

    /**
     * Enumerates the payment status options for an invoice.
     */
    public enum PaymentStatus {
        FAILED,
        WAITING,
        SUCCESS;
    }

    public Timestamp time;
    public int buyerId, renterId;
    public BusRating rating;
    public PaymentStatus status;

    /**
     * Constructs an Invoice object with buyer and renter IDs.
     *
     * @param buyerId  The ID of the buyer.
     * @param renterId The ID of the renter.
     */
    protected Invoice(int buyerId, int renterId) {
        this.buyerId = buyerId;
        this.renterId = renterId;
        this.rating = BusRating.NONE;
        this.status = PaymentStatus.WAITING;

        long now = System.currentTimeMillis();
        Timestamp waktuSekarang = new Timestamp(now);
        this.time = waktuSekarang;
    }

    /**
     * Constructs an Invoice object with buyer and renter instances.
     *
     * @param buyer  The buyer account instance.
     * @param renter The renter instance.
     */
    public Invoice(Account buyer, Renter renter) {
        this.buyerId = buyer.id;
        this.renterId = renter.id;
        this.rating = BusRating.NONE;
        this.status = PaymentStatus.WAITING;

        long now = System.currentTimeMillis();
        Timestamp waktuSekarang = new Timestamp(now);
        this.time = waktuSekarang;
    }

    /**
     * Provides a string representation of the Invoice object.
     *
     * @return A string representation displaying invoice details.
     */
    public String toString() {
        return this.time + " " + this.buyerId + " " + this.renterId + " " + this.rating + " " + this.status;
    }
}