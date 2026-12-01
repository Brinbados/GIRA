public class Station {

    private int capacity;
    private String name;
    private Bike[] bikes;
    private int numOfBikes;


    public Station(String name, int capacity){
        this.name = name;
        this.capacity = capacity;
        bikes = new Bike[capacity];
        numOfBikes = 0;
    }

    public void addBike(Bike bike){
        bikes[numOfBikes++] = bike;

    }

    public String getStationName(){
        return name;
    }

    public int getCapacity(){
        return capacity;
    }

    public boolean isStationFull(){
       return numOfBikes == capacity;
    }





}
