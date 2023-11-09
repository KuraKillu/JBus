package com.SuryaDharmasaputraSoerosoJBusIO;

public class Review extends Serializable
{
    public String date, desc;
    
    public Review (String date, String desc){
        this.date = date;
        this.desc = desc;
    }
    
    public String toString(){
        return "tanggal: " + this.date + "\n" + "Deskripsi: " + this.desc + "\n";
    }
}
