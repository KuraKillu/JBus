package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.*;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;

import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

/**
 * Controller handling bus-related operations.
 */
@RestController
@RequestMapping("/bus")
public class BusController implements BasicGetController<Bus>{

    /** The JSON table containing Bus objects. */
    @JsonAutowired(value = Bus.class, filepath =
            "src/main/java/com/SuryaDharmasaputraSoerosoJBusIO/json/bus.json")
    public static JsonTable<Bus> busTable;

    /**
     * Retrieves the JSON table containing Bus objects.
     *
     * @return The JSON table of Bus objects
     */
    public JsonTable<Bus> getJsonTable() {
        return null;
    }

    /**
     * Creates a new bus.
     *
     * @param accountId         The ID of the account associated with the bus
     * @param name              The name of the bus
     * @param capacity          The capacity of the bus
     * @param facilities        The list of facilities available in the bus
     * @param busType           The type of the bus
     * @param price             The price of the bus
     * @param stationDepartureId The ID of the departure station
     * @param stationArrivalId  The ID of the arrival station
     * @return BaseResponse indicating the result of the bus creation process
     */
    @PostMapping("/create")
    public BaseResponse<Bus> create(
            @RequestParam int accountId,
            @RequestParam String name,
            @RequestParam int capacity,
            @RequestParam List<Facility> facilities,
            @RequestParam BusType busType,
            @RequestParam int price,
            @RequestParam int stationDepartureId,
            @RequestParam int stationArrivalId){
       try {
           if (AccountController.accountTable.get(accountId) == null || AccountController.accountTable.get(accountId).company == null)
               return new BaseResponse<>(false, "Account is not valid", null);
           if (StationController.stationTable.get(stationDepartureId) == null || StationController.stationTable.get(stationArrivalId) == null)
               return new BaseResponse<>(false, "Station is not valid", null);

           Price priceNew;
           Bus newBus = new Bus(name, facilities, priceNew = new Price(price), capacity, busType,
                   StationController.stationTable.get(stationDepartureId), StationController.stationTable.get(stationArrivalId));
           busTable.add(newBus);
           return new BaseResponse<>(true, "Bus added", newBus);
       } catch(Exception E){
           return new BaseResponse<>(false, "Bus failed to be added", null);
       }
    }

    /**
     * Adds a schedule for a specific bus.
     *
     * @param busId The ID of the bus to add the schedule for
     * @param time  The time for the new schedule
     * @return BaseResponse indicating the result of the schedule addition process
     */
    @PostMapping("/addSchedule")
    public BaseResponse<Bus> addSchedule(
            @RequestParam int busId,
            @RequestParam String time){
        try {
            Bus bus = Algorithm.<Bus>find(busTable, b -> b.id == busId);
            if (bus == null) {
                return new BaseResponse<>(false, "Bus tidak ditemukan", null);
            }

            Timestamp timestamp = Timestamp.valueOf(time);

            try{
                bus.addSchedule(timestamp);
            }catch (Exception e){
                return new BaseResponse<>(false, e.getMessage(), null);
            }

            return new BaseResponse<>(true, "Berhasil menambahkan jadwal", bus);
        } catch (Exception e) {
            return new BaseResponse<>(false, "Gagal melakukan operasi", null);
        }
    }

    /**
     * Retrieves buses associated with a specific account.
     *
     * @param accountId The ID of the account to retrieve buses for
     * @return A list of Bus objects associated with the specified account
     */
    @GetMapping("/getMyBus")
    public List<Bus> getMyBus(@RequestParam int accountId) {
        return Algorithm.<Bus>collect(getJsonTable(),
                b->b.accountId==accountId);
    }
}