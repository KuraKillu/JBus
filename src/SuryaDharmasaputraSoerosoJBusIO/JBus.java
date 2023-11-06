package SuryaDharmasaputraSoerosoJBusIO;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

public class JBus {

    public static List<Bus> filterByDeparture(List<Bus> buses, City departure, int page, int pageSize){
        List <Bus> filterDep = new ArrayList<Bus>();

        for (Bus bus : buses){
            if(bus.departure.city.equals(departure)){
                filterDep.add(bus);
            }
        }
        return Algorithm.paginate(filterDep, page, pageSize, pred -> true);
    }

    public static List<Bus> filterByPrice(List<Bus> buses, int min, int max){
        List <Bus> filterPrice = new ArrayList<Bus>();

        for (Bus bus : buses){
            if(bus.price.price >= min && bus.price.price <= max){
                filterPrice.add(bus);
            }
        }
        return filterPrice;
    }

    public static Bus filterBusId(List<Bus> buses, int id){
        for (Bus bus: buses) {
            if (bus.id == id) {
                return bus;
            }
        }
        return null;
    }

    public static List <Bus> filterByDepartureAndArrival(List<Bus> buses, City departure, City arrival, int page, int pageSize){
        List <Bus> filterDepArr = new ArrayList<Bus>();
        for (Bus bus : buses){
            if(bus.departure.city.equals(departure) && bus.arrival.city.equals(arrival)){
                filterDepArr.add(bus);
            }
        }
        return Algorithm.paginate(filterDepArr, page, pageSize, pred -> true);
    }
    public static void main(String[] args) {
        try{
            String filepath = "C:\\Users\\Surya\\Documents\\Codes\\Java\\JBus\\data\\accountDatabase.json";
            JsonTable<Account> accTable = new JsonTable<>(Account.class, filepath);

            Account acc = new Account("Dio", "dio@gmail.com","NgikNgok");
            accTable.add(acc);

            JsonTable.writeJson(accTable, filepath);
            for(Account account : accTable){
                System.out.println(account);
            }
        }
        catch (Throwable t){
            t.printStackTrace();
        }
    }
}