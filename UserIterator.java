public class UserIterator {
    private User[] users;
    private int size;
    private int nextIndex;

    public UserIterator(User[] users, int size){
        this.users = users;
        this.size = size;
        nextIndex = 0;
    }

    public boolean hasNext(){
        return nextIndex < size;
    }

    public User next(){
        return users[nextIndex++];
    }

}



