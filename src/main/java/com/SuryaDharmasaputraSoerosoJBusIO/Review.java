package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

/**
 * The Review class represents a review entity with associated details like date and description.
 */
public class Review extends Serializable {
    /**
     * The date of the review.
     */
    public String date;

    /**
     * The description or content of the review.
     */
    public String desc;

    /**
     * Constructs a Review object with the provided date and description.
     *
     * @param date The date of the review.
     * @param desc The description or content of the review.
     */
    public Review(String date, String desc) {
        this.date = date;
        this.desc = desc;
    }

    /**
     * Returns a string representation of the Review object, displaying its date and description.
     *
     * @return A string representing the date and description of the review.
     */
    public String toString() {
        return "tanggal: " + this.date + "\n" + "Deskripsi: " + this.desc + "\n";
    }
}