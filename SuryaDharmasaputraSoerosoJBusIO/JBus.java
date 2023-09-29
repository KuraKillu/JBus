    package SuryaDharmasaputraSoerosoJBusIO;

public class JBus{

        public static void main(String[] args){
            Price[] unfilteredArray = new Price[5];
            for (int i = 0; i < unfilteredArray.length; i++){
                int j = 5000;
                unfilteredArray[i] = new Price((i + 1)*j);
            }
            
            System.out.println("Price List");
            
            for (Price price : unfilteredArray){
                System.out.println(price.price);
            }
            
            System.out.println("Below 12000.0");
            System.out.println(Validate.filter(unfilteredArray, 12000, true));
            System.out.println("Above 10000.0");
            System.out.println(Validate.filter(unfilteredArray, 10000, false));
        }
        
        /*public static Bus createBus(){
            Price price = new Price(750000,5);
            Bus bus = new Bus (69, "Netlab Bus", Facility.LUNCH, price, 25);
            return bus;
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

