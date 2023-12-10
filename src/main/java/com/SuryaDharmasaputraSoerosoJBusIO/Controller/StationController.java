package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.Bus;
import com.SuryaDharmasaputraSoerosoJBusIO.City;
import com.SuryaDharmasaputraSoerosoJBusIO.Station;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller handling station-related operations.
 */
@RestController
@RequestMapping("/station")
public class StationController implements BasicGetController<Station> {
    /** The JSON table containing Station objects. */
    public static @JsonAutowired(value = Station.class, filepath = "src/main/java/com/SuryaDharmasaputraSoerosoJBusIO/json/station.json") JsonTable<Station> stationTable;
    @Override
    public JsonTable<Station> getJsonTable() {
        return stationTable;
    }

    /**
     * Retrieves all stations.
     *
     * @return A list of all Station objects
     */
    //Add new Station
    @GetMapping("/getAll")
    public List<Station> getAllStation() {return getJsonTable();}

    /**
     * Creates a new station.
     *
     * @param city        The city of the station
     * @param stationName The name of the station
     * @param address     The address of the station
     * @return BaseResponse indicating the result of creating a station
     */
    @PostMapping("/create")
    public BaseResponse<Station> createStation(
            @RequestParam String city,
            @RequestParam String stationName,
            @RequestParam String address
    ) {
        try {
            // Validate parameters
            if (stationName.isBlank() || city.isBlank() || address.isBlank()) {
                return new BaseResponse<>(false, "Parameter values cannot be blank or null", null);
            }

            // Validate city as a valid enum value
            City cityEnum = City.valueOf(city.toUpperCase());

            // Create a new station using the provided details
            Station newStation = new Station(stationName, cityEnum, address);

            // Add the new station to the stationTable
            stationTable.add(newStation);

            //Success response message
            return new BaseResponse<>(true, "Station added successfully", newStation);
        } catch (IllegalArgumentException e) {
            // Handle invalid enum value
            return new BaseResponse<>(false, "Invalid city value", null);
        } catch (Exception e) {
            // Handle other unexpected errors
            return new BaseResponse<>(false, "An error occurred while adding the station", null);
        }
    }
}