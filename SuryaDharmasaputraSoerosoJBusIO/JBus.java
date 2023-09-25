    package SuryaDharmasaputraSoerosoJBusIO;

public class JBus{

        public static void main(String[] args){
            Review testReview = new Review(1, "23 August 2023", "Bad Quality");
            Price testPrice = new Price(100000, 20000);
            Station testDeparture = new Station(2, "Depok Terminal", City.DEPOK, "Jl. Margonda Raya");
            Station testArrival = new Station(3, "Halte UI", City.JAKARTA, "Universitas Indonesia");
            Bus testBus = new Bus(1, "Busway", Facility.AC, testPrice, 50, BusType.REGULER, City.DEPOK, testDeparture, testArrival);
            Account testAccount = new Account(1, "Bob", "bob@gmail.com", "bob");
            Rating testRating = new Rating();
            System.out.println(testReview);
            System.out.println(testBus);
            System.out.println(testAccount);
            System.out.println(testPrice);
            System.out.println(testRating);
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

