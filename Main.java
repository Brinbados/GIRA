import java.util.Scanner;
import java.io.*;


public class Main{
    private static final String INSTALL_CMD = "install";
    private static final String ADD_CMD = "add";
    private static final String REGISTER_CMD = "register";
    private static final String PICKUP_CMD = "pickup";
    private static final String RETURN_CMD = "return";
    private static final String STATION_CMD = "station";
    private static final String PAY_CMD = "pay";
    private static final String TOP_CMD = "top";
    private static final String EXIT_CMD = "exit";

    private static final String INSTALL_TXT = "Station %s is available with %d docking stations.\n";

    private static final String UNDEFINED_CAPACITY_TXT = "Station %s cannot be created with %d capacity docking stations.\n";

    private static final String ADD_TXT = "Station %s now has bike %s in one of its docking stations.\n";

    private static final String STATION_NOT_FOUND_TXT = "Station %s not found.\n";
    private static final String NO_AVAILABLE_DOCKS_TXT = "Station %s does not have available docks.\n";

    private static final String REGISTER_TXT = "User %s successfully registered with balance %.2f euros.\n";

    private static final String PICKUP_TXT = "Bike %s unlocked.\n";
    private static final String USER_NOT_FOUND_TXT = "User %s not registered.\n";
    private static final String USER_ALREADY_RIDING_TXT = "User %s already riding.\n";
    private static final String INSUFFICIENT_FUNDS_TXT = "Insufficient funds.";
    private static final String UNAVAILABLE_BIKE_TXT = "No bike available.";

    private static final String RETURN_TXT = "Bike returned. Cost: %.2f euros.\n";
    private static final String USER_NOT_RIDING_TXT = "User %s is not riding.\n";
    private static final String FULL_STATION_TXT = "Station %s is full.\n";

    private static final String STATION_TXT = "%s: %d/%d docks occupied.\n";
    private static final String DOCKED_BIKES_TXT = "%s, %d%%.\n";
    private static final String NO_BIKES_TXT = "Station %s has no bikes.\n";

    private static final String PAY_TXT = "%s has a balance of %.2f euros.\n";
    private static final String INVALID_AMOUNT_TXT = "Invalid amount %.2f euros.\n";

    private static final String TOP_TXT = "%s, %d, %d minutes.\n";
    private static final String NO_TRIPS_TXT = "No trips registered.";

    private static final String REPEAT_STATION_TXT = "Station %s already exists.\n";
    private static final String REPEAT_BIKE_TXT = "Bike %s already exists.\n";
    private static final String REPEAT_USER_TXT = "User %s already registered.\n";

    private static final String EXIT_TXT = "Application exited.\n";
    private static final String INVALID_CMD = "Invalid command.\n";

    private static final int COST_PER_CHUNK = 1;
    private static final double CENTS_TO_EUROS = 100;

    private static final SystemGIRA gira = new SystemGIRA();

    private static void procInstall(Scanner in){
        String name = in.next();
        int capacity = in.nextInt();// tenho q por um nextline aqui pq o moonshark e retardado??
        in.nextLine();
        //tenho q fazer uma condicao casso seje null o nome?
        if (capacity <= 0)//tem problema de ter isso aqui??, tenho q criar uma const pra 0
            System.out.printf(UNDEFINED_CAPACITY_TXT, name, capacity);
        else if (gira.hasStation(name))
            System.out.printf(REPEAT_STATION_TXT, name);
        else {
            gira.addStation(name, capacity);
            System.out.printf(INSTALL_TXT, name, capacity);
        }

    }

    private static void procAdd(Scanner in){
        String bikeId = in.next();
        String stationName = in.next();
        in.nextLine();//n sei se e preciso

        Station station = gira.getStation(stationName);

        if(station == null)
            System.out.printf(STATION_NOT_FOUND_TXT, stationName);
        else if(gira.hasBike(bikeId))
            System.out.printf(REPEAT_BIKE_TXT, bikeId);
        else if(station.isStationFull())
            System.out.printf(NO_AVAILABLE_DOCKS_TXT, stationName);
        else {
            gira.addBike(bikeId, station);
            System.out.printf(ADD_TXT, stationName, bikeId);
        }
    }

    private static void procRegister(Scanner in){
        String userName = in.next();
        double funds = in.nextDouble();// posso modificar logo aqui a cena dos negativo?
        in.nextLine();

        if(gira.hasUser(userName))
            System.out.printf(REPEAT_USER_TXT, userName);
        else {
            gira.addUser(userName, funds);
            User user = gira.getUser(userName);
            System.out.printf(REGISTER_TXT, userName, user.getFunds());
        }
    }

    private static void procPickup(Scanner in){
        String userName = in.next();
        String stationName = in.next();
        int instantMin = in.nextInt();
        in.nextLine();

        Station station = gira.getStation(stationName);
        User user = gira.getUser(userName);
        //se ele for a uma estacao com bikes com 0% de bateria?
        if(user == null)
            System.out.printf(USER_NOT_FOUND_TXT, userName);
        else if(station == null)
            System.out.printf(STATION_NOT_FOUND_TXT, stationName);
        else if(user.getIsRiding())
            System.out.printf(USER_ALREADY_RIDING_TXT, userName);
        else if(user.getFunds() < COST_PER_CHUNK)
            System.out.println(INSUFFICIENT_FUNDS_TXT);
        else if(station.getNumOfBikes() == 0 || gira.hasNotEnoughBattery(station, user))//numero magico?
            System.out.println(UNAVAILABLE_BIKE_TXT);
        else{
            Bike juiciest = gira.fullestBike(station, user);
            gira.removeBike(station, juiciest);
            gira.setUser(juiciest, user, instantMin);
            gira.bikeBatteryCharged(juiciest, instantMin);
            System.out.printf(PICKUP_TXT, juiciest.getBikeId());
        }
    }

    private static void procReturn(Scanner in){
        String userName = in.next();
        String stationName = in.next();
        int endTime = in.nextInt();
        in.nextLine();
        User user = gira.getUser(userName);
        Station station = gira.getStation(stationName);

        if(user == null)
            System.out.printf(USER_NOT_FOUND_TXT, userName);
        else if(station == null)
            System.out.printf(STATION_NOT_FOUND_TXT, stationName);
        else if(!user.getIsRiding())
            System.out.printf(USER_NOT_RIDING_TXT, userName);
        else if(station.isStationFull())
            System.out.printf(FULL_STATION_TXT, stationName);
        else{
            // n acho q tenho q tirar a bike do user como ela muda dps quando ele for levantar outra
            gira.reAddBike(user.getUserBike(), station);
            gira.bikeBatteryUsed(user, endTime);
            System.out.printf(RETURN_TXT,gira.payAmount(user, endTime));
        }
    }

    private static void procStation(Scanner in){
        String stationName = in.next();
        int instantMin = in.nextInt();
        in.nextLine();
        Station station = gira.getStation(stationName);
        if(station == null)
            System.out.printf(STATION_NOT_FOUND_TXT, stationName);
        else if(station.getNumOfBikes() == 0)
            System.out.printf(NO_BIKES_TXT, stationName);
        else {

            // n sei se tem problema pedir a classe station no main
            System.out.printf(STATION_TXT, stationName, station.getNumOfBikes(), station.getCapacity());
            for (int i = 0; i < station.getNumOfBikes(); i++) {
                Bike bike = station.getBike(i);
                gira.bikeBatteryCharged(bike, instantMin);
                System.out.printf(DOCKED_BIKES_TXT, bike.getBikeId(), bike.getBattery());
            }
        }

    }

    private static void procPay(Scanner in){
        String userName = in.next();
        double amount = in.nextDouble();
        in.nextLine();
        User user = gira.getUser(userName);
        if(user == null)
            System.out.printf(USER_NOT_FOUND_TXT, userName);
        else if(amount < 0)
            System.out.printf(INVALID_AMOUNT_TXT, amount/CENTS_TO_EUROS);
        else{
            gira.addFunds(user, amount);
            System.out.printf(PAY_TXT, userName, user.getFunds());
        }
    }

    private static void procTop(){
        if(!gira.hasTripsOccurred())
            System.out.println(NO_TRIPS_TXT);//movimento ilegal??
        else{
            gira.userMostTrips();
            UserIterator it = gira.mostTripsIterator();
            while (it.hasNext()){
                User user = it.next();
                System.out.printf(TOP_TXT, user.getUserName(), user.getNumOfTrips(), user.getTotalTimeTravel());
            }
        }
    }

    private static void executeCommands(Scanner in){
        String option;
        do{
            option = in.next();
            switch(option){
                case INSTALL_CMD  -> procInstall(in);
                case ADD_CMD      -> procAdd(in);
                case REGISTER_CMD -> procRegister(in);
                case PICKUP_CMD   -> procPickup(in);
                case RETURN_CMD   -> procReturn(in);
                case STATION_CMD  -> procStation(in);
                case PAY_CMD      -> procPay(in);
                case TOP_CMD      -> procTop();
                case EXIT_CMD     -> System.out.printf(EXIT_TXT);
                default           -> System.out.printf(INVALID_CMD);
            }
        } while(!option.equals(EXIT_CMD));
    }

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        executeCommands(input);
        input.close();
    }
}
