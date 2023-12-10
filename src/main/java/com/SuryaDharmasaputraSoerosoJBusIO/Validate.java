package com.SuryaDharmasaputraSoerosoJBusIO;
import java.util.ArrayList;

/**
 * The Validate class contains methods for filtering Price objects based on certain criteria.
 */
public class Validate {
    /**
     * Constructs a Validate object.
     */
    public Validate (){
        
    }

    /**
     * Filters an array of Price objects based on a specified value and condition.
     *
     * @param list  The array of Price objects to filter
     * @param value The value used for comparison
     * @param less  A boolean indicating the comparison condition:
     *              - If true, filters Price objects with prices less than or equal to the value
     *              - If false, filters Price objects with prices greater than the value
     * @return An ArrayList containing the filtered prices based on the condition
     */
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