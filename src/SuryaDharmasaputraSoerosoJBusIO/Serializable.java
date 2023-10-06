package SuryaDharmasaputraSoerosoJBusIO;

import java.util.HashMap;

public class Serializable{
    public final int id;
    private static HashMap <Class<?>, Integer> mapCounter  = new HashMap<Class<?>, Integer>();

    protected  Serializable(){
        if (mapCounter == null){
            this.id = 0;
        }
        else{
            mapCounter.put(getClass(), mapCounter.get(getClass()) + 1);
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
        if(serializable.id == this.id){
            return true;
        }
        return false;
    }

    public boolean equals(Object object){
        if (object instanceof Serializable){
            Serializable id = (Serializable)object;
            if (id.id == this.id){
                return true;
            }
        }
        return false;
    }
}