public class SystemGIRA {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int GROW_FACTOR = 2;

    private Station[] stations;
    private static int numOfStations;

    public SystemGIRA(){
        numOfStations = 0;
        stations = new Station[DEFAULT_CAPACITY];
    }


    public void addStation(String name, int capacity){
        if(isFull(stations, numOfStations))
            grow(stations, numOfStations);

        stations[numOfStations++] = new Station(name,capacity);
    }

    private void grow(Object[] vector, int size){
        Object[] tmp = new Object[vector.length * GROW_FACTOR];
        for (int i=0; i < size; i++)
            tmp[i] = vector[i];
        vector = tmp;
    }

    private boolean isFull(Object[] vector, int size){
        return vector.length == size;
    }

}
