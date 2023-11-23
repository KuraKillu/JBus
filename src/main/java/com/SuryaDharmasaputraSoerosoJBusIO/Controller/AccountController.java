package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.Account;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import com.SuryaDharmasaputraSoerosoJBusIO.Algorithm;
import com.SuryaDharmasaputraSoerosoJBusIO.Renter;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/account")
public class AccountController implements BasicGetController<Account>{
    @JsonAutowired(
            value = Account.class,
            filepath = "src//main//java//com//SuryaDharmasaputraSoerosoJBusIO//json//accountDB.json")
    public static JsonTable<Account> accountTable;

    @GetMapping
    String index() { return "account page"; }

    public JsonTable<Account> getJsonTable(){
        return accountTable;
    }

    @PostMapping("/register")
    BaseResponse<Account> register (
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password){
        try{
        Account newAccount = new Account(name, email, password);

        if (name.isBlank())
            return new BaseResponse<>(false, "(Nama kosong)", null);
            else if (newAccount.validate())
                return new BaseResponse<>(false, "(Email/Password tidak sesuai ketentuan)", null);
                else if (Algorithm.<Account>exists(accountTable, val -> val.email.equals(email)))
                    return new BaseResponse<>(false, "(Email sudah ada yang memakai)", null);

        accountTable.add(newAccount);
        return new BaseResponse<>(true, "Berhasil register", newAccount);
        }catch (Exception e){
            return new BaseResponse<>(false, "Akun gagal didaftarkan", null);
        }
    }

    @PostMapping("/login")
    BaseResponse<Account> login(
            @RequestParam String email,
            @RequestParam String password){

        try {
            Account newAccount = Algorithm.<Account>find(accountTable, val -> val.email.equals(email) && val.password.equals(password));

            if (newAccount != null)
                return new BaseResponse<>(true, "Login berhasil", newAccount);

            return new BaseResponse<>(false, "(Invalid Account)", null);
        }catch (Exception e){
            return new BaseResponse<>(false, "Login tidak berhasil", null);
        }
    }

    @PostMapping ("/{id}/registerRenter")
    BaseResponse<Renter> registerRenter(
            @PathVariable int id,
            @RequestParam String companyName,
            @RequestParam String address,
            @RequestParam String phoneNumber){
        try {
            Account newAccount = getById(id);

            if (getById(id) != null && newAccount.company.equals(companyName)) {
                Renter renter = new Renter(companyName, address, phoneNumber);
                newAccount.company = renter;
                return new BaseResponse<>(true, "Register Berhasil", renter);
            }
            return new BaseResponse<>(false, "(Akun tidak valid/sudah ada)", null);
        }catch (Exception e){
            return new BaseResponse<>(false, "Renter gagal diregistrasi", null);
        }
    }

    @PostMapping ("/{id}/topUp")
    BaseResponse<Double> topUp(
            @PathVariable int id,
            @RequestParam double amount){
        try{
        if(Algorithm.<Account>exists(getJsonTable(),val -> val.id == id && val.topUp(amount))){
            return new BaseResponse<>(true, "Top Up Berhasil", getById(id).balance);
        }
        return new BaseResponse<>(false, "Invalid Account", null);
    }catch(Exception e) {
            return new BaseResponse<>(false, "Top Up tidak Berhasil", null);
        }
    }
}
