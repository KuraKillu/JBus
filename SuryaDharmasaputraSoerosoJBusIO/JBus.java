package SuryaDharmasaputraSoerosoJBusIO;

public class JBus{

        public static void main(String[] args){
            System.out.println("sip");
        }
        
        public static int getBusId(){
            return 0;
        }
        
        public static String getBusName(){
            return "Bus";
        }
        
        public static boolean isDiscount(){
            return true;
        }
        
        public static float getDiscountPercentage(int beforeDiscount, int afterDiscount){
            if (beforeDiscount < afterDiscount){
                return 0.0f;
            }
            else{
                float persentase = (beforeDiscount - afterDiscount) * 100;
                return persentase;
            }
        }
        
        public static int getDiscountedPrice(int price, float discountPercentage){
            if (discountPercentage > 100.f){
                return 0;
            }
            else{
                float hargaDiskon = price * (100 - discountPercentage);
                return (int)hargaDiskon;
            }
        }
        
        public static int getOriginalPrice(int discountedPrice, float discountPercentage){
            float original = (discountedPrice/(100-discountPercentage)) * 100;
            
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
            int admin = getAdminFee(price);
            int harga = (numberOfSeat * price) + admin;
            
            return harga;
        }
}

