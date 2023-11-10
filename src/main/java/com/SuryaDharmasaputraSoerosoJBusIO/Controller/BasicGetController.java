package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.Algorithm;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface BasicGetController  <T extends Serializable>{
    abstract public JsonTable<T> getJsonTable();

    @RequestMapping(value = "/page", method = RequestMethod.GET)
    public default List<T> getPage(@RequestParam(value = "/page", defaultValue = "0")int page,
    @RequestParam(value = "size", defaultValue = "5") int pageSize){
        return Algorithm.<T>paginate(getJsonTable(),page,pageSize,bool -> true);
    }

    @GetMapping("/{id}")
    public default T getById(@PathVariable int id){
        return Algorithm.<T>find(getJsonTable(), idVal -> idVal.id == id);
    }


}