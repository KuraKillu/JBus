package SuryaDharmasaputraSoerosoJBusIO;

public class Account extends Serializable{
    public String email, name, password;
    
    public Account (int id,String name, String email, String password){
        super (id);
        this.email = email;
        this.name = name;
        this.password = password;
    }
}