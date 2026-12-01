public class BikeIterator {
    private Bike[] bikes;
    private int size;
    private int nextIndex;

    public BikeIterator(Bike[] bikes, int size){
        this.bikes = bikes;
        this.size = size;
        nextIndex = 0;
    }

    public boolean hasNext(){
        return nextIndex < size;
    }

    public Bike next(){
        return bikes[nextIndex++];
    }

}
