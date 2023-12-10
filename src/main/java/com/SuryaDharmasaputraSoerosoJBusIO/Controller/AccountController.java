package com.SuryaDharmasaputraSoerosoJBusIO.Controller;

import com.SuryaDharmasaputraSoerosoJBusIO.*;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonAutowired;
import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.JsonTable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller handling account-related operations.
 */
@RestController
@RequestMapping("/account")
public class AccountController implements BasicGetController<Account>{
    /**
     * The table containing Account objects.
     */
    @JsonAutowired(
            value = Account.class,
            filepath = "src//main//java//com//SuryaDharmasaputraSoerosoJBusIO//json//accountDB.json")
    public static JsonTable<Account> accountTable;

    @GetMapping
    String index() { return "account page"; }

    /**
     * Returns the JSON table containing Account objects.
     *
     * @return The JSON table of Account objects
     */
    public JsonTable<Account> getJsonTable(){
        return accountTable;
    }

    /**
     * Handles registration of a new account.
     *
     * @param name     The name of the account owner
     * @param email    The email of the account
     * @param password The password of the account
     * @return BaseResponse indicating the result of the registration process
     */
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

    /**
     * Handles login for an account.
     *
     * @param email    The email of the account
     * @param password The password of the account
     * @return BaseResponse indicating the result of the login process
     */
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

    /**
     * Registers a Renter for a specific account.
     *
     * @param id           The ID of the account
     * @param companyName  The name of the company associated with the renter
     * @param address      The address of the renter
     * @param phoneNumber  The phone number of the renter
     * @return BaseResponse indicating the result of the renter registration process
     */
    @PostMapping ("/{id}/registerRenter")
    BaseResponse<Renter> registerRenter(
            @PathVariable int id,
            @RequestParam String companyName,
            @RequestParam String address,
            @RequestParam String phoneNumber){
        try {
            Account newAccount = getById(id);

            if (getById(id) != null) {
                Renter renter = new Renter(companyName, address, phoneNumber);
                newAccount.company = renter;
                return new BaseResponse<>(true, "Register Berhasil", renter);
            }
            return new BaseResponse<>(false, "(Akun tidak valid/sudah ada)", null);
        }catch (Exception e){
            return new BaseResponse<>(false, "Renter gagal diregistrasi", null);
        }
    }

    /**
     * Handles top-up operation for an account.
     *
     * @param id     The ID of the account
     * @param amount The amount to be topped up
     * @return BaseResponse indicating the result of the top-up operation
     */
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