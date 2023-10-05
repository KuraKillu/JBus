package SuryaDharmasaputraSoerosoJBusIO;

public class Review extends Serializable
{
    public String date, desc;
    
    public Review (int id, String date, String desc){
        super (id);
        this.date = date;
        this.desc = desc;
    }
    
    public String toString(){
        return "tanggal: " + this.date + "\n" + "Deskripsi: " + this.desc + "\n";
    }
}
