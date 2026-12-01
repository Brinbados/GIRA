public class User {

    private String userName;
    private int startRiding;
    private double funds;
    private boolean isRiding;
    private Bike ridingOne;

    public User(String name, double balance){
        userName = name;
        isRiding = false;
        startRiding = 0;
        if(balance < 0)// faco um boolean isNegative??
            this.funds = 0;
        else
            this.funds = balance/100;
    }

    public void userBike(Bike ridingOne, int startRiding){
        this.ridingOne = ridingOne;
        this.startRiding = startRiding;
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

    public void setIsRiding(boolean isRiding){
        this.isRiding = isRiding;
    }


}
