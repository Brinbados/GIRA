public class Bike {
    private int battery;
    private int parkedInstant;
    private String bikeId;
    private String parkedStation;

    public Bike(String id, String station){
        battery = 100;
        bikeId = id;
        parkedStation = station;
    }

    public void setParkedInstant(int instant){
        parkedInstant = instant;
    }

    public void setBattery(int battery){
        this.battery = battery;
    }

    public int compareTo(Bike other){
        int result = battery - other.getBattery();
        if(result != 0) return result;
        else
            return other.getBikeId().compareToIgnoreCase(bikeId);
    }

    public int getParkedInstant(){
        return parkedInstant;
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
