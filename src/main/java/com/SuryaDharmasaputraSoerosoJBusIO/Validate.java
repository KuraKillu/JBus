package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.ArrayList;

public class Validate
{
    public Validate (){
        
    }
    
    public static ArrayList<Double> filter(Price[] list, int value, boolean less){
        ArrayList<Double> listNew = new ArrayList<Double>();
        for (Price harga: list){
            if (less){
                if(harga.price <= value){
                    listNew.add(harga.price);
                }
            }
            else{
                if(harga.price > value){
                    listNew.add(harga.price);
                }
            }
        }
        return listNew;
    }
}   