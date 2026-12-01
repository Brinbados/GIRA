public class StationIterator {
    private Station[] stations;
    private int size;
    private int nextIndex;

    public StationIterator(Station[] stations, int size){
        this.stations = stations;
        this.size = size;
        nextIndex = 0;
    }

    public boolean hasNext(){
        return nextIndex < size;
    }

    public Station next(){
        return stations[nextIndex++];
    }

}