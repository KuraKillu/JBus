package SuryaDharmasaputraSoerosoJBusIO;

import java.util.*;

public class JBus{

        public static void main(String[] args){
            /*  for (int i = 0; i < unfilteredArray.length; i++){
                int j = 5000;
                unfilteredArray[i] = new Price((i + 1)*j);
            }
            
            System.out.println("Price List");
            
            for (Price price : unfilteredArray){
                System.out.println(price.price);
            }
            
            ArrayList <Price> arrBelow = Validate.filter(unfilteredArray, 12000, true);
            ArrayList <Price> arrAbove = Validate.filter(unfilteredArray, 10000, false);
            
            
            System.out.println("\nBelow 12000.0");
            for(Price price : arrBelow) {
                System.out.println(price.price);
            }
            System.out.println("\nAbove 10000.0");
            for(Price price : arrAbove){
                System.out.println(price.price);
            }*/
            
            Bus testBus = createBus();
            
            Payment testPayment = new Payment (1,1,1,testBus.id,"S1");
            System.out.println(testPayment.getDepartureInfo());
            System.out.println(testPayment.getTime());
            
            Calendar schedule1 = Calendar.getInstance();
            testBus.addSchedule(schedule1);
            Calendar schedule2 = Calendar.getInstance();
            schedule2.add(Calendar.DAY_OF_MONTH, 3);
            testBus.addSchedule(schedule2);
            
            for(Schedule s: testBus.schedules){
                testBus.printSchedule(s);
            }
        }
        
        public static Bus createBus() {
        Price price = new Price(750000, 5);
        Bus bus = new Bus(1, "Netlab Bus", Facility.LUNCH, price, 25, BusType.REGULER, City.BANDUNG, new Station(1, "Depok Terminal", City.DEPOK, "Jl. Margonda Raya"), new Station(2, "Halte UI", City.JAKARTA, "Universitas Indonesia"));
        return bus;
        }
        /*public static int getBusId(){
            return 0;
        }
        
        public static String getBusName(){
            return "Bus";
        }
        
        public static boolean isDiscount(){
            return true;
        }
        
        public static float getDiscountPercentage(int beforeDiscount, int afterDiscount){          
            if (beforeDiscount != afterDiscount){
                float persentase = ((float)beforeDiscount - (float)afterDiscount)/(float)beforeDiscount * 100;
                return persentase;
            }else{
                return 0.0f;
            }
        }
        
        public static int getDiscountedPrice(int price, float discountPercentage){
            if (discountPercentage > 100.f){
                return 0;
            }
            else{
                float hargaDiskon = (price * (100 - discountPercentage))/100;
                return (int)hargaDiskon;
            }
        }
        
        public static int getOriginalPrice(int discountedPrice, float discountPercentage){
            float original = (discountedPrice/(100 - discountPercentage)) * 100;
            
            return (int) original;
        }
        
        public static float getAdminFeePercentage(){
            return 0.05f;
        }
        
        public static int getAdminFee(int price){
            float persenAdmin = getAdminFeePercentage();
            
            float adminBiaya = price * persenAdmin;
            return (int) adminBiaya;
        }
        
        public static int getTotalPrice(int price, int numberOfSeat){
            int admin = getAdminFee(price * numberOfSeat);
            int harga = (numberOfSeat * price) + admin;
            
            return harga;
        }*/
}

