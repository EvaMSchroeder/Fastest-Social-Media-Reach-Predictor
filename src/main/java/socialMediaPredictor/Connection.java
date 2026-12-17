package socialMediaPredictor;

/**
 * Connection class that describes the relationship between two users
 */
public class Connection {
    /*destination represents the user on the other end of the connection*/
    private User destination;
    /*delayTime represents the amount of time it takes for information to pass between users*/
    private double delayTime;

    public Connection(User destination, double delayTime){
        this.destination=destination;
        this.delayTime=delayTime;
    }

    public User getDestination(){
        return destination;
    }

    public double getDelayTime(){
        return delayTime;
    }

}
