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

    public Bike[] getBikes(){
        return bikes;
    }

    public Bike getBike(int pos){
        return bikes[pos];
    }

    public void setBikes(Bike[] modBikes){
        bikes = modBikes;

    }

    public void setNumOfBikes(int numOfBikes){
        this.numOfBikes = numOfBikes;
    }

    public String getStationName(){
        return name;
    }

    public int getCapacity(){
        return capacity;
    }

    public int getNumOfBikes(){
        return numOfBikes;
    }

    public boolean isStationFull(){
       return numOfBikes == capacity;
    }





}
