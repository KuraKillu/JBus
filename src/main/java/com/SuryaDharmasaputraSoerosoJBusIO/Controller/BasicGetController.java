package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.Algorithm;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Interface for basic GET operations on objects of type T, which must be Serializable.
 *
 * @param <T> The type of objects handled by this controller, which must implement Serializable
 */
public interface BasicGetController <T extends Serializable>{
    /**
     * Retrieves the JSON table for objects of type T.
     *
     * @return The JSON table containing objects of type T
     */
    abstract public JsonTable<T> getJsonTable();

    /**
     * Retrieves a paginated list of objects of type T based on page number and page size.
     *
     * @param page     The page number to retrieve
     * @param pageSize The size of each page
     * @return A list of objects of type T representing the requested page
     */
    @RequestMapping(value = "/page", method = RequestMethod.GET)
    public default List<T> getPage(@RequestParam(value = "/page", defaultValue = "0")int page,
    @RequestParam(value = "size", defaultValue = "5") int pageSize){
        return Algorithm.<T>paginate(getJsonTable(),page,pageSize,bool -> true);
    }

    /**
     * Retrieves an object of type T by its ID.
     *
     * @param id The ID of the object to retrieve
     * @return The object of type T with the specified ID
     */
    @GetMapping("/{id}")
    public default T getById(@PathVariable int id){
        return Algorithm.<T>find(getJsonTable(), idVal -> idVal.id == id);
    }
}