package SuryaDharmasaputraSoerosoJBusIO;

import java.util.HashMap;

public class Serializable{
    public final int id;
    private static HashMap <Class<?>, Integer> mapCounter  = new HashMap<>();

    protected  Serializable(){
        if (mapCounter.containsKey(getClass())==false){
            this.id = 0;
            mapCounter.put(getClass(),0);
        }
        else{
            mapCounter.replace(getClass(), mapCounter.get(getClass()) + 1);
            this.id = mapCounter.get(getClass());
        }
    }

    public static <T> Integer getLastAssignedId (Class<T> access){
        return mapCounter.get(access);
    }

    public static <T> Integer setLastAssignedId (Class<T> set, int id){
        return mapCounter.replace(set, id);
    }

    public int compareTo(Serializable compare){
        return Integer.compare(this.id, compare.id);
    }

    public boolean equals(Serializable serializable){
        return serializable.id == this.id;
    }

    public boolean equals(Object object){
        if (object instanceof Serializable){
            Serializable id = (Serializable)object;
            return id.id == this.id;
        }
        return false;
    }
}