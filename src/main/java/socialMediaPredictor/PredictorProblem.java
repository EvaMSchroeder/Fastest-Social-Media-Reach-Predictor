package socialMediaPredictor;

/**
 * PredictorProblem describes the problem we are attempting to solve using the fastest path algorithm
 * <p>
 *     A predictor problem has a SocialGraph representing the connections between all users, a user that is
 *     designated as the "creator" or source user, and a user that is designated as the "targetAudience" or
 *     target user.
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */
public class PredictorProblem {
    private SocialGraph graph;
    private User creator;
    private User targetAudience;

    public PredictorProblem(SocialGraph graph, User creator, User targetAudience){
        this.graph= graph;
        this.creator= creator;
        this.targetAudience= targetAudience;
    }
    public SocialGraph getGraph(){
        return graph;
    }
    public User getCreator(){
        return creator;
    }

    public User getTargetAudience(){
        return targetAudience;
    }

    public ReachResult solve(){
        Predictor p = new Predictor(graph);
        return p.findFastestPath(creator, targetAudience);
    }

}
