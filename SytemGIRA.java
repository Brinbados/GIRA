public class SystemGIRA {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROW_FACTOR = 2;
    private static final int MINIMUM_BATTERY_REQUIREMENT = 20;
    private static final int TIME_TILL_BATTERY_LOSS = 5;
    private static final int PAY_CHUNKS = 45;
    private static final double COST_PER_CHUNK = 1;
    private static final double CENTS_TO_EUROS = 100;


    private Station[] stations;
    private int numOfStations;
    private Bike[] bikes;
    private int numOfBikes;
    private User[] users;
    private User[] mostTrips;
    private int numOfUsers;
    private int numOfMostTrips;
    public int totalNumOfTrips;

    public SystemGIRA(){
        numOfStations = 0;
        numOfBikes = 0;
        numOfUsers = 0;
        numOfMostTrips = 0;
        totalNumOfTrips = 0;
        stations = new Station[DEFAULT_CAPACITY];
        bikes = new Bike[DEFAULT_CAPACITY];
        users = new User[DEFAULT_CAPACITY];
        mostTrips = new User[DEFAULT_CAPACITY];
    }

    //cria um novo iterator toda vez q precisa
    public StationIterator stationIterator() {
        return new StationIterator(stations, numOfStations);
    }

    public BikeIterator bikeIterator() {
        return new BikeIterator(bikes, numOfBikes);
    }// fazer um pro global e outro

    public UserIterator userIterator() {
        return new UserIterator(users, numOfUsers);
    }

    public UserIterator mostTripsIterator() {
        return new UserIterator(mostTrips, numOfMostTrips);
    }

    public void addStation(String name, int capacity){
        if(isFull(stations, numOfStations))
            growStations();
        stations[numOfStations++] = new Station(name,capacity);
    }

    public void addBike(String bikeId, Station station){
        if(isFull(bikes, numOfBikes))
            growBikes();
        Bike addedBike = bikes[numOfBikes++] = new Bike(bikeId);
        station.addBike(addedBike);
    }

    public void addUser(String userName, double funds){
        if(isFull(users, numOfUsers))
            growUsers();
        users[numOfUsers++] = new User(userName, funds);
    }

    public void addMostTrips(User user){
        if(isFull(mostTrips, numOfMostTrips))
            growMostTrips();

        int i = numOfMostTrips - 1;

        while(i >= 0 && user.compareTo(mostTrips[i]) > 0) {
            mostTrips[i + 1] = mostTrips[i];
            i--;
        }
        mostTrips[i + 1] = user;
        numOfMostTrips++;
    }

    public void reAddBike(Bike bike, Station station){
        station.addBike(bike);

    }

    public Station getStation(String name){
        StationIterator it = stationIterator();
        while(it.hasNext()){
            Station station = it.next();
            if(station.getStationName().equalsIgnoreCase(name))
                return station;
        }
        return null;
    }

    public User getUser(String userName){
        UserIterator it = userIterator();
        while(it.hasNext()){
            User user = it.next();
            if(user.getUserName().equalsIgnoreCase(userName))
                return user;
        }
        return null;
    }

    public Bike fullestBike(Station station, User user){
        BikeIterator it = new BikeIterator(station.getBikes(), station.getNumOfBikes());
        Bike fullest = it.next();

        while (it.hasNext()){
            Bike nextOne = it.next();
            if(fullest.compareTo(nextOne) < 0 )
                fullest = nextOne;
        }
        return fullest;
    }

    public boolean hasNotEnoughBattery(Station station, User user){
        return fullestBike(station, user).getBattery() < MINIMUM_BATTERY_REQUIREMENT;
    }

    public void removeBike(Station station, Bike bike){
        Bike[] stationBikes = station.getBikes();
        int numOfBikes = station.getNumOfBikes();
        BikeIterator it = new BikeIterator(stationBikes, numOfBikes);

        Bike[] tmp = new Bike[station.getCapacity()];
        int i = 0;
        while(it.hasNext()){
            if(!it.next().getBikeId().equals(bike.getBikeId())){
                tmp[i++] = stationBikes[i];
            }
        }
        station.setBikes(tmp);
        station.setNumOfBikes(numOfBikes - 1);
    }

    public void userMostTrips(){
         numOfMostTrips = 0;
        UserIterator it = userIterator();
        User tripped = it.next();
        while(it.hasNext()) {
            User nextOne = it.next();
            if (tripped.compareTo(nextOne) <= 0)
                tripped = nextOne;
        }
        int mostTrips = tripped.getNumOfTrips();

        it = userIterator();
        while(it.hasNext()) {
            User user = it.next();
            if (user.getNumOfTrips() == mostTrips)
                addMostTrips(user);
        }
    }

    public double payAmount(User user, int endTime){
        int timeUsed = endTime - user.getStartRiding();
        int fundsNeeded = timeUsed / PAY_CHUNKS;
        double funds = user.getFunds();
        user.addTrip();
        user.setIsRiding(false);
        totalNumOfTrips++;

        if(timeUsed % PAY_CHUNKS > 0){
            user.setFunds(funds - fundsNeeded - COST_PER_CHUNK);
            return fundsNeeded + COST_PER_CHUNK;
        }
        else{
            user.setFunds(funds - fundsNeeded);
            return fundsNeeded;
        }
    }

    public void bikeBatteryUsed(User user, int endTime){
        Bike usedBike = user.getUserBike();
        usedBike.setParkedInstant(endTime);
        // Um bocado redundante as variaveis aqui so q fica bem mais claro n sei se e bom ou mal
        int timeUsed = endTime - user.getStartRiding();
        user.addTime(timeUsed);
        int batteryLoss = timeUsed / TIME_TILL_BATTERY_LOSS;
        int bikeBattery = usedBike.getBattery();
        int usedBattery = bikeBattery - batteryLoss;
        if(usedBattery <= 0)
            usedBike.setBattery(0);
        else
            usedBike.setBattery(usedBattery);
    }

    public void setUser(Bike bike, User user, int startTime){
        user.userBike(bike, startTime);
        user.setIsRiding(true);
    }

    public void bikeBatteryCharged(Bike bike, int endTime){
        // Um bocado redundante as variaveis aqui so q fica bem mais claro n sei se e bom ou mal
        int timeCharging = endTime - bike.getParkedInstant();
        int bikeBattery = bike.getBattery();
        int chargedBattery = bikeBattery + timeCharging;
        bike.setParkedInstant(endTime);

        if(chargedBattery >= 100)
            bike.setBattery(100);
        else
            bike.setBattery(chargedBattery);
    }

    public void addFunds(User user, double amount){
        double userFunds = user.getFunds();//nescesario por claridade???
        user.setFunds(userFunds + amount/CENTS_TO_EUROS);
    }

    public boolean hasStation(String name){
        return getStation(name) != null;
    }

    public boolean hasBike(String bikeId){
        BikeIterator it = bikeIterator();   // percorre o vetor global
        while (it.hasNext())
            if (it.next().getBikeId().equalsIgnoreCase(bikeId))//posso usar isso?? E é para
                                                                // todo bikeId ser completamente differnte
                return true;
        return false;
    }

    public boolean hasUser(String userName){
        return getUser(userName) != null;
    }

    public boolean hasTripsOccurred(){
        return totalNumOfTrips > 0;
    }

    private void growStations(){
        Station[] tmp = new Station[stations.length * GROW_FACTOR];
        for (int i = 0; i < numOfStations; i++)
            tmp[i] = stations[i];
        stations = tmp;
    }

    private void growBikes(){
        Bike[] tmp = new Bike[bikes.length * GROW_FACTOR];
        for (int i = 0; i < numOfBikes; i++)
            tmp[i] = bikes[i];
        bikes = tmp;
    }

    private void growUsers(){
        User[] tmp = new User[users.length * GROW_FACTOR];
        for (int i = 0; i < numOfUsers; i++){
            tmp[i] = users[i];
        }
        users = tmp;
    }

    private void growMostTrips(){
        User[] tmp = new User[mostTrips.length * GROW_FACTOR];
        for (int i = 0; i < numOfMostTrips; i++){
            tmp[i] = mostTrips[i];
        }
        mostTrips = tmp;
    }

    private boolean isFull(Object[] vector, int size){
        return vector.length == size;
    }

}
