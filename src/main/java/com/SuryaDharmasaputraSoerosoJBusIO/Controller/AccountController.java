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
            filepath = "C:\\Users\\Surya\\Documents\\Codes\\Java\\JBus\\src\\main\\java\\com\\SuryaDharmasaputraSoerosoJBusIO\\dbjson")
    public static JsonTable<Account> accountTable;

    /*
    @PostMapping("/register")
    Account register
            (
                    @RequestParam String name,
                    @RequestParam String email,
                    @RequestParam String password
            )
    {
        return new Account(name, email, password);
    }

    @Override
    public JsonTable<Account> getJsonTable() {
        return null;
    }

    @GetMapping("/{id}")
    String getById(@PathVariable int id) { return "account id " + id + " not found!"; }*/

    @GetMapping
    String index() { return "account page"; }

    public JsonTable<Account> getJsonTable(){
        return accountTable;
    }

    @PostMapping("/register")
    BaseResponse<Account> register (
            @RequestParam String nama,
            @RequestParam String email,
            @RequestParam String pass){

        Account newAccount = new Account(nama, email, pass);

        if (nama.isBlank() || !newAccount.validate() || Algorithm.<Account>exists(accountTable, emailVal -> emailVal.email.equals(email)))
            return new BaseResponse<>(false, "Gagal register", null);
        else{
            accountTable.add(newAccount);
            return new BaseResponse<>(true, "Berhasil register", newAccount);
        }
    }

    @PostMapping("/login")
    BaseResponse<Account> login(
            @RequestParam String email,
            @RequestParam String password){
        Account newAccount = Algorithm.<Account>find(accountTable, emailVal -> emailVal.email.equals(email) && emailVal.password.equals(password));

        if ( newAccount != null)
            return new BaseResponse<>(true, "Login berhasil", newAccount);
        else
            return new BaseResponse<>(false, "Invalid Account", null);
    }

    @PostMapping ("/{id}/registerRenter")
    BaseResponse<Renter> registerRenter(
            @PathVariable int id,
            @RequestParam String companyName,
            @RequestParam String address,
            @RequestParam String phoneNumber){
        if (getById(id) == null)
            return new BaseResponse<>(false, "Invalid Account", null);
        else{
            Account newAccount = getById(id);
            newAccount.company = new Renter(companyName, phoneNumber, address);
            Renter companyAcc = newAccount.company;

            return new BaseResponse<>(true, "Register Berhasil", companyAcc);
        }
    }

    @PostMapping ("/{id}/topUP")
    BaseResponse<Double> topUp(
            @PathVariable int id,
            @RequestParam double amount
    ){
        if(Algorithm.<Account>exists(getJsonTable(),t -> t.id == id && t.topUp(amount)))
            return new BaseResponse<>(true, "Top Up Berhasil", getById(id).balance);
        else
            return new BaseResponse<>(false, "Invalid Account", null);
    }
}
