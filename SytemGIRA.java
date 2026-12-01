public class SystemGIRA {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROW_FACTOR = 2;

    private Station[] stations;
    private int numOfStations;
    private Bike[] bikes;
    private int numOfBikes;
    private User[] users;
    private int numOfUsers;

    public SystemGIRA(){
        numOfStations = 0;
        numOfBikes = 0;
        numOfUsers = 0;
        stations = new Station[DEFAULT_CAPACITY];
        bikes = new Bike[DEFAULT_CAPACITY];
        users = new User[DEFAULT_CAPACITY];
    }

    //cria um novo iterator toda vez q precisa
    public StationIterator stationIterator() {
        return new StationIterator(stations, numOfStations);
    }

    public BikeIterator bikeIterator() {
        return new BikeIterator(bikes, numOfBikes);
    }

    public UserIterator userIterator() {
        return new UserIterator(users, numOfUsers);
    }

    public void addStation(String name, int capacity){
        if(isFull(stations, numOfStations))
            growStations();
        stations[numOfStations++] = new Station(name,capacity);
    }

    public void addBike(String bikeId, Station station){
        if(isFull(bikes, numOfBikes))
            growBikes();
        Bike addedBike = bikes[numOfBikes++] = new Bike(bikeId, station.getStationName());
        station.addBike(addedBike);
    }

    public void addUser(String userName, double funds){
        if(isFull(users, numOfUsers))
            growUsers();
        users[numOfUsers++] = new User(userName, funds);
    }

    public Station getStation(String name){
        StationIterator it = stationIterator();
        while(it.hasNext()){
            Station station = it.next();
            if(station.getStationName().equals(name))
                return station;
        }
        return null;
    }

    public User getUser(String userName){
        UserIterator it = userIterator();
        while(it.hasNext()){
            User user = it.next();
            if(user.getUserName().equals(userName))
                return user;
        }
        return null;
    }

    public Bike fullestBike(Station station, User user){
        BikeIterator it = new BikeIterator(station.getBikes(), station.getNumOfBikes());
        user.setIsRiding(true);
        Bike fullest = it.next();
        while (it.hasNext()){
            Bike nextOne = it.next();

            if(it.hasNext() && fullest.getBattery() < nextOne.getBattery() )
                fullest = nextOne;
            else if(fullest.getBattery() == nextOne.getBattery()){
                // se o primeiro string for alfabeticamente antes return um valor negativo
                 if(fullest.getBikeId().compareToIgnoreCase(nextOne.getBikeId()) < 0)
                    return fullest;
                else
                    return it.next();
            }
        }
        return fullest;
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

    private boolean isFull(Object[] vector, int size){
        return vector.length == size;
    }

}
