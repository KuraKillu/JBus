package com.SuryaDharmasaputraSoerosoJBusIO;

import com.SuryaDharmasaputraSoerosoJBusIO.dbjson.Serializable;

/**
 * Represents a voucher with specific attributes such as name, code, type, minimum, and cut values.
 */
public class Voucher extends Serializable {
   public String name;
   private boolean used;
   public double minimum, cut;
   public int code;
   public Type type;

    /**
     * Constructs a Voucher object.
     *
     * @param id      The identifier of the voucher
     * @param name    The name of the voucher
     * @param code    The code associated with the voucher
     * @param type    The type of the voucher (REBATE or DISCOUNT)
     * @param minimum The minimum value for applying the voucher
     * @param cut     The discount or reduction value provided by the voucher
     */
   public Voucher (int id, String name, int code, Type type, double minimum, double cut){
       this.name = name;
       this.used = false;
       this.minimum = minimum;
       this.cut = cut;
       this.type = type;
   }

    /**
     * Checks if the voucher has been used.
     *
     * @return True if the voucher has been used, otherwise false
     */
   public boolean isUsed(){
       return this.used;
   }

    /**
     * Checks if the voucher can be applied to a given price object.
     *
     * @param price The Price object to which the voucher is applied
     * @return True if the voucher can be applied, otherwise false
     */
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

    /**
     * Applies the voucher to a given price object and returns the discounted price.
     *
     * @param price The Price object to which the voucher is applied
     * @return The discounted price after applying the voucher
     */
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

    /**
     * Reads the content of the voucher.
     *
     * @param content The content to be read
     * @return Always returns true
     */
   public boolean read (String content){
       return true;
   }

    /**
     * Writes the voucher content.
     *
     * @return Always returns 0
     */
   public Object write(){
       return 0;
   }
}