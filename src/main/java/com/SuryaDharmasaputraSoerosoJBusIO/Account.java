package com.SuryaDharmasaputraSoerosoJBusIO;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Account extends Serializable {
    
    public String email, name, password;
    public Renter company;
    public double balance;

    public static final String REGEX_PASSWORD = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z.]+[a-zA-Z]+$";
    public static final String REGEX_EMAIL = "^[a-zA-Z0-9]+@[a-zA-Z_]+?\\.[a-zA-Z.]+[a-zA-Z]+$";
    
    public Account (String name, String email, String password){
        this.email = email;
        this.name = name;
        this.password = password;
        this.balance = 0;
    }
    
    public String toString(){
        return "\nemail: " + this.email + "\nnama: " + this.name + "\nPass: " + this.password;
    }
    
    /*public boolean read(String content){
        return true;
    }
    
    public Object write(){
        return 0;
    }*/

    public boolean validate(){
        Pattern passPattern = Pattern.compile(REGEX_PASSWORD);
        Pattern emailPattern = Pattern.compile(REGEX_EMAIL);

        Matcher emailFound = passPattern.matcher(email);
        Matcher passFound = emailPattern.matcher(password);

        boolean email = emailFound.find();
        boolean pass = passFound.find();

        return email && pass;
    }

    public boolean topUp(double balance){
        if (balance > 0){
            this.balance += balance;
            return true;
        }
        return false;
    }
}