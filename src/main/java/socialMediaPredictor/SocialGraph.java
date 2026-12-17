package socialMediaPredictor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * SocialGraph class that maintains an adjacency list of connections between users
 */
public class SocialGraph {
    private Map<User, List<Connection>>adjacencyList;

    public SocialGraph(){
        adjacencyList = new HashMap<>();
    }

    /**
     * Adds a user to the graph
     * @param user user to be added, containing the username and a list of connections
     */
    public void addUser(User user){
        adjacencyList.putIfAbsent(user, new ArrayList<Connection>());
    }

    /**
     * Create a new connection between two users
     * @param from first user
     * @param to second user
     * @param delay amount of time it takes for information to pass between the users
     */
    public void addConnection(User from, User to, double delay){
        adjacencyList.putIfAbsent(from, new ArrayList<>());
        adjacencyList.putIfAbsent(to, new ArrayList<>());
        adjacencyList.get(from).add(new Connection(to, delay));
    }

    public Map<User, List<Connection>> getAdjacencyList(){
        return adjacencyList;
    }

    @Override
    public String toString(){
        return adjacencyList.toString();
    }
}
