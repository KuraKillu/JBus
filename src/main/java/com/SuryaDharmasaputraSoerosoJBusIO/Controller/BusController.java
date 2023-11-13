package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.Bus;
import com.SuryaDharmasaputraSoerosoJBusIO.BusType;
import com.SuryaDharmasaputraSoerosoJBusIO.Facility;
import com.SuryaDharmasaputraSoerosoJBusIO.Price;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusController implements BasicGetController<Bus>{

    @JsonAutowired(value = Bus.class, filepath =
            "src\\main\\java\\com\\SuryaDharmasaputraSoerosoJBusIO\\json\\station.json")
    public static JsonTable<Bus> busTable;

    public JsonTable<Bus> getJsonTable() {
        return null;
    }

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
        if(AccountController.accountTable.get(accountId) == null || AccountController.accountTable.get(accountId).company == null){
            return new BaseResponse<>(false, "Account is not valid", null);
        }
        if(StationController.stationTable.get(stationDepartureId) == null || StationController.stationTable.get(stationArrivalId) != null){
            return new BaseResponse<>(false, "Station is not valid", null);
        }

        Price priceNew;
        Bus newBus = new Bus(name, facilities, priceNew = new Price(price), capacity, busType,
                StationController.stationTable.get(stationDepartureId), StationController.stationTable.get(stationArrivalId));
        busTable.add(newBus);
        return new BaseResponse<>(true, "Bus added", newBus);
    }

    @PostMapping("/addSchedule")
    public BaseResponse<Bus> addSchedule(
            @RequestParam int busId,
            @RequestParam String time){
        
    }
}