package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.*;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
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
       try {
           if (AccountController.accountTable.get(accountId) == null || AccountController.accountTable.get(accountId).company == null)
               return new BaseResponse<>(false, "Account is not valid", null);
           if (StationController.stationTable.get(stationDepartureId) == null || StationController.stationTable.get(stationArrivalId) != null)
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
}