public class User {

    private String userName;
    private double funds;

    public User(String name, double balance){
        userName = name;
        if(balance < 0)// faco um boolean isNegative??
            this.funds = 0;
        else
            this.funds = balance/100;

    }

    public String getUserName(){
        return userName;
    }

    public double getFunds(){
        return funds;
    }


}
