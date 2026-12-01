public class Bike {
    private int battery;
    private boolean isParked;
    private String bikeId;
    private String parkedStation;

    public Bike(String id, String station){
        battery = 100;
        isParked = true;
        bikeId = id;
        parkedStation = station;
    }

   public int getBattery(){
        return battery;
   }

   public String getBikeId(){
        return bikeId;
   }

   public String getParkedStation(){
        return parkedStation;
   }

}
