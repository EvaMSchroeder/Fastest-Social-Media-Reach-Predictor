package socialMediaPredictor;

public class UserDistance implements Comparable<UserDistance>{
    private User user;
    private double distance;

    public UserDistance(User user, double distance){
        this.user=user;
        this.distance=distance;
    }

    public User getUser(){
        return user;
    }

    public double getDistance(){
        return distance;
    }

    @Override
    public int compareTo(UserDistance other){
        /*returns positive number if this distance is greater than the other distance, negative
        if this distance is less than the other distance, and 0 if the distances are equal*/
        return Double.compare(this.distance, other.distance);
    }

    @Override
    public String toString(){
        return "(" + user+ ", "+ distance + ")";
    }


}
