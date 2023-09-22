package SuryaDharmasaputraSoerosoJBusIO;

public class JBus{

        public static void main(String[] args){
         Bus testBus = createBus();
         System.out.println(testBus.name);
         System.out.println(testBus.facility);
         System.out.println(testBus.price.price);
         System.out.println(testBus.capacity);
        }
        
        public static Bus createBus(){
            Price price = new Price(750000,5);
            Bus bus = new Bus (69, "Netlab Bus", Facility.LUNCH, price, 25);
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

