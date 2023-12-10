package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Represents an account with basic information and balance.
 */
public class Account extends Serializable {

    /**
     * Email address of the account.
     */
    public String email;

    /**
     * Name of the account holder.
     */
    public String name;

    /**
     * Password associated with the account.
     */
    public String password;

    /**
     * Company information associated with the account.
     */
    public Renter company;

    /**
     * Current balance in the account.
     */
    public double balance;

    /**
     * Regular expression pattern for password validation.
     */
    public static final String REGEX_PASSWORD = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z.]+[a-zA-Z]+$";

    /**
     * Regular expression pattern for email validation.
     */
    public static final String REGEX_EMAIL = "^[a-zA-Z0-9]+@[a-zA-Z_]+?\\.[a-zA-Z.]+[a-zA-Z]+$";

    /**
     * Constructs an Account object with specified name, email, and password.
     *
     * @param name     The name associated with the account.
     * @param email    The email associated with the account.
     * @param password The password associated with the account.
     */
    public Account(String name, String email, String password) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.balance = 0;
    }

    /**
     * Returns a string representation of the Account object.
     *
     * @return A string containing the email, name, and password of the account.
     */
    public String toString() {
        return "\nemail: " + this.email + "\nnama: " + this.name + "\nPass: " + this.password;
    }

    /**
     * Validates the email and password format based on predefined regex patterns.
     *
     * @return true if both email and password match their respective regex patterns, otherwise false.
     */
    public boolean validate() {
        Pattern passPattern = Pattern.compile(REGEX_PASSWORD);
        Pattern emailPattern = Pattern.compile(REGEX_EMAIL);

        Matcher emailMatcher = passPattern.matcher(email);
        Matcher passMatcher = emailPattern.matcher(password);

        boolean emailValid = emailMatcher.find();
        boolean passValid = passMatcher.find();

        return emailValid && passValid;
    }

    /**
     * Adds the specified amount to the current balance if the amount is positive.
     *
     * @param balance The amount to be added to the current balance.
     * @return true if the balance was successfully topped up, otherwise false.
     */
    public boolean topUp(double balance) {
        if (balance > 0) {
            this.balance += balance;
            return true;
        }
        return false;
    }
}
