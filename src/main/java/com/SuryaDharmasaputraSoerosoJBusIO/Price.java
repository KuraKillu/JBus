package com.SuryaDharmasaputraSoerosoJBusIO;

/**
 * The Price class represents pricing information including the base price and any associated rebate.
 */
public class Price {
    /**
     * The base price before any deductions or rebates.
     */
    public double price;

    /**
     * The amount of rebate applied to the price.
     */
    public double rebate;

    /**
     * Constructs a Price object with a given base price and zero rebate.
     *
     * @param price The base price of the product/service.
     */
    public Price(double price) {
        this.price = price;
        this.rebate = 0;
    }

    /**
     * Constructs a Price object with a given base price and rebate amount.
     *
     * @param price  The base price of the product/service.
     * @param rebate The amount of rebate applied to the price.
     */
    public Price(double price, double rebate) {
        this.price = price;
        this.rebate = rebate;
    }

    /**
     * Generates a string representation of the Price object.
     *
     * @return A string containing the base price and rebate of the Price object.
     */
    public String toString() {
        return "\n>price: " + this.price + "\n>rebate: " + this.rebate;
    }
}