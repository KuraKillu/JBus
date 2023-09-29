package SuryaDharmasaputraSoerosoJBusIO;
import java.util.ArrayList;

public class Validate
{
    public Validate (){
        
    }
    
    public static ArrayList <Price> filter(Price[] list, int value, boolean less){
        ArrayList <Price> listNew = new ArrayList<Price>();
        if (less == true){
            for (Price harga: list){
                if(harga.price <= value){
                    listNew.add(harga);
                }
            }
        }
        else{
            for (Price harga: list){
                if(harga.price > value){
                    listNew.add(harga);
                }
            }
        }
        return listNew;
    }
}   