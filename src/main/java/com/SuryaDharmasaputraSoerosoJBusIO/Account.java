package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Account extends Serializable{
    
    public String email, name, password;

    public static final String REGEX_PASSWORD = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])[A-Za-z0-9\\S]{8,}$";
    public static final String REGEX_EMAIL = "^[a-zA-Z0-9]+@[a-zA-Z]+(.[a-zA-Z]+)+$";
    
    public Account (String name, String email, String password){
        this.email = email;
        this.name = name;
        this.password = password;
    }
    
    public String toString(){
        return "\nemail: " + this.email + "\nnama: " + this.name + "\nPass: " + this.password;
    }
    
    public boolean read(String content){
        return true;
    }
    
    public Object write(){
        return 0;
    }

    public boolean validate(){
        Pattern passPattern = Pattern.compile(REGEX_PASSWORD);
        Pattern emailPattern = Pattern.compile(REGEX_EMAIL);

        Matcher emailFound = passPattern.matcher(email);
        Matcher passFound = emailPattern.matcher(password);

        boolean email = emailFound.find();
        boolean pass = passFound.find();

        return email && pass;
    }
}