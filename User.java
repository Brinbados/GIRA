public class User {

    private String userName;
    private int startRiding;
    private int endRiding;
    private int numOfTrips;
    private int totalTimeTravel;
    private double funds;
    private boolean isRiding;
    private Bike ridingOne;

    public User(String name, double balance){
        userName = name;
        isRiding = false;
        startRiding = 0;
        numOfTrips = 0;
        totalTimeTravel = 0;
        if(balance < 0)// faco um boolean isNegative??
            this.funds = 0;
        else
            this.funds = balance/100;
    }

    public void userBike(Bike ridingOne, int startRiding){
        this.ridingOne = ridingOne;
        this.startRiding = startRiding;
    }

    public void addTrip(){
        numOfTrips++;
    }

    public void addTime(int time){
        totalTimeTravel += time;
    }

    public Bike getUserBike(){
        return ridingOne;
    }

    public String getUserName(){
        return userName;
    }

    public double getFunds(){
        return funds;
    }

    public boolean getIsRiding(){
        return isRiding;
    }

    public int getStartRiding(){
        return startRiding;
    }
    public int getNumOfTrips(){
        return numOfTrips;
    }

    public int getTotalTimeTravel() {
        return totalTimeTravel;
    }

    public int compareTo(User other){
        int result = numOfTrips - other.getNumOfTrips();
        if(result != 0) return result;
        else {
            result = totalTimeTravel - other.getTotalTimeTravel();
            if (result != 0) return result;
            else
                return other.getUserName().compareToIgnoreCase(userName);

        }
    }



    public void setIsRiding(boolean isRiding){
        this.isRiding = isRiding;
    }

    public void setFunds(double funds){
        this.funds = funds;
    }


}
