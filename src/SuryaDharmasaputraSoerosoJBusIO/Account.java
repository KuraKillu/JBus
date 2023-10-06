package SuryaDharmasaputraSoerosoJBusIO;

public class Account extends Serializable implements FileParser{
    
    public String email, name, password;
    
    public Account (String name, String email, String password){
        this.email = email;
        this.name = name;
        this.password = password;
    }
    
    public String toString(){
        return "\nemail: " + this.email + "\nnama: " + this.name + "\nPass: " + this.password;
    }
    
    public boolean read(String content){
        return true;
    }
    
    public Object write(){
        return 0;
    }
}