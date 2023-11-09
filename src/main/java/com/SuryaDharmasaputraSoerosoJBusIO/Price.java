package com.SuryaDharmasaputraSoerosoJBusIO;

public class Price
{
    public double price, rebate;
    //public int discount;
    
    public Price(double price){
        this.price = price;
        //this.discount= 0;
        this.rebate = 0;
    }
    
    /*public Price (double price, int discount){
        this.price = price;
        this.discount = discount;
        this.rebate = 0;
    }*/
    
    public Price(double price, double rebate){
        this.price = price;
        this.rebate = rebate;
        //this.discount = 0;
    } 
    
    /*private double getDiscountedPrice(){
        if(this.discount >= 100.0){
            return 0.0;
        }else{
            return this.price - (this.discount/100 * this.price);
        }
    }
    
    private double getRebatedPrice(){
        if (this.rebate > this.price){
            return 0.0;
        }else{
            return this.price - this.rebate;
        }
    }*/
    
    public String toString(){
        return "\n>price: "+ this.price +"\n>rebate: " + this.rebate;
    }
}