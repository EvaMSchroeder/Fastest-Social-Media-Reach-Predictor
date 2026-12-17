package socialMediaPredictor;
import java.util.List;
public class ReachResult {
    private double totalTime;
    private List<User>path;

    public ReachResult(double totalTime, List<User>path){
        this.totalTime= totalTime;
        this.path = path;
    }
    public double getTotalTime(){
        return totalTime;
    }
    public List<User> getPath(){
        return path;
    }
    @Override
    public String toString(){
        return "ReachResult{"+ "total time= "+ totalTime+", path: "+path+"}";
    }
}
