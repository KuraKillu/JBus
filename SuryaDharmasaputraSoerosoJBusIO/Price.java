package SuryaDharmasaputraSoerosoJBusIO;

public class Price
{
    public double price, rebate;
    public int discount;
    
    public Price(double price){
        this.price = price;
        this.discount= 0;
        this.rebate = 0;
    }
    public Price (double price, int discount){
        this.price = price;
        this.discount = discount;
        this.rebate = 0;
    }
    public Price(double price, double rebate){
        this.price = price;
        this.rebate = discount;
        this.discount = 0;
    } 
    
    private double getDiscountedPrice(){
        if(this.discount >= 100){
            return 0;
        }else{
            return this.price - this.discount;
        }
    }
    
    private double getRebatedPrice(){
        double hargaRebated = this.price - this.rebate;
        
        if (this.rebate > this.price){
            return 2*hargaRebated - hargaRebated; 
        }else{
            return hargaRebated;
        }
    }
}