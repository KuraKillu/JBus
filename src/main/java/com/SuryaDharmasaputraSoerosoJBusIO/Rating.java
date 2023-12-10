package com.SuryaDharmasaputraSoerosoJBusIO;

/**
 * The Rating class represents a rating system by counting and calculating the total rating and average rating.
 */
public class Rating {
    private long count;
    private long total;

    /**
     * Constructs a Rating object with initial count and total set to zero.
     */
    public Rating() {
        this.count = this.total = 0;
    }

    /**
     * Inserts a rating value into the rating system and updates the total and count.
     *
     * @param rating The rating value to be inserted.
     */
    public void insert(int rating) {
        this.total += rating;
        ++this.count;
    }

    /**
     * Retrieves the total sum of ratings.
     *
     * @return The total sum of ratings.
     */
    public long getTotal() {
        return this.total;
    }

    /**
     * Calculates and retrieves the average rating.
     *
     * @return The average rating.
     */
    public double getAverage() {
        if (this.count <= 0) {
            return 0;
        } else {
            return (double) this.total / this.count;
        }
    }

    /**
     * Retrieves the count of ratings.
     *
     * @return The count of ratings.
     */
    public long getCount() {
        return this.count;
    }

    /**
     * Generates a string representation of the Rating object, displaying count and total rating.
     *
     * @return A string containing count and total rating information.
     */
    public String toString() {
        return "\nCount: " + this.count + "\nTotal: " + this.total;
    }
}