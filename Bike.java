public class Bike {
    private int battery;
    private int leftInstant;
    private String bikeId;
    private String parkedStation;

    public Bike(String id, String station){
        battery = 100;
        bikeId = id;
        parkedStation = station;
    }

    public void setLeftInstant(int instant){
        leftInstant = instant;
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
