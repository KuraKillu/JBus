package com.SuryaDharmasaputraSoerosoJBusIO;

public class Rating
{
  private long count, total;
  
  public Rating(){
      this.count = this.total = 0;
  }
  
  public void insert(int rating){
      this.total += rating;
      ++ this.count;
  }
  
  public long getTotal(){
      return this.total;
  }
  
  public double getAverage(){
      if (this.count <= 0){
          return 0;
        }else{
            double rating = this.total/this.count;
            return rating;
        }
  }
  
  public long getCount(){
      return this.count;
  }
  
  public String toString(){
      return "\nCount: " + this.count + "\nTotal: " + this.total;
  }
}