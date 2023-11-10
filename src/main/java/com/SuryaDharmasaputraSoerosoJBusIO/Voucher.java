package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

public class Voucher extends Serializable {
   public String name;
   private boolean used;
   public double minimum, cut;
   public int code;
   public Type type;
   
   public Voucher (int id, String name, int code, Type type, double minimum, double cut){
       this.name = name;
       this.used = false;
       this.minimum = minimum;
       this.cut = cut;
       this.type = type;
   }
   
   public boolean isUsed(){
       return this.used;
   }
   
   public boolean canApply (Price price){
       if(price.price > this.minimum){
           if(this.used == false){
               return true;
           }else{
               return false;
           }
       }else{
        return false;
       }
   }
   
   public double apply (Price price){
       this.used = true;
       if (this.type != Type.REBATE){
           if(this.cut >= 100.0){
               return 0.0;
           }else{
               return price.price - (this.cut/100)*price.price;
           }
       }else{
           if (this.cut > price.price){
               return 0.0;
           }else{
              return price.price - this.cut; 
           }
       }
   }
   
   public boolean read (String content){
       return true;
   }
   
   public Object write(){
       return 0;
   }
}