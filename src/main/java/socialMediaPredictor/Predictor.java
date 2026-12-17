package socialMediaPredictor;

import java.util.*;

/**
 * Social Media Predictor is the shortest-path algorithm modeled after Dijkstra's algorithm
 * <p>
 *     Social Media Predictor seeks to find the shortest amount of time it would take a social
 *     media post made by one user to reach a specific audience member through a network of
 *     users.
 * </p>
 *
 * @author Eva Schroeder
 * @version 1.0
 */

public class Predictor {
    private SocialGraph graph;
    private Map<User, Double> distances;
    private Map<User, User>previous;
    private PriorityQueue<UserDistance>queue;

    /**
     * initialize distances
     */
    private void initializeDistances(User source){
        /*first clear the distances*/
        distances.clear();
        /*iterate through the list of users*/
        for(User user: graph.getAdjacencyList().keySet()){
            /*by default, set the distances to every other user to a large number*/
            distances.put(user, Double.POSITIVE_INFINITY);
        }
        /*and put the distance to itself as 0*/
        distances.put(source, 0.0);
    }

    public Predictor(SocialGraph graph){
        this.graph= graph;
        distances= new HashMap<>();
        previous = new HashMap<>();
        queue = new PriorityQueue<>();
    }

    /**
     * algorithm to find the fastest path from the poster to the specified audience member
     * @param source the user who posted the content
     * @param destination the user who is viewing the content
     * @return ReachResult containing the information regarding the fastest path and the time it takes
     */
    public ReachResult findFastestPath(User source, User destination){
        /*make sure all maps are cleared at the start*/
        distances.clear();
        previous.clear();
        queue.clear();
        /*check if the source is the destination*/
        if(source.equals(destination)){
            /*if so, create a new path that will consist of only that user*/
            List<User>path = new ArrayList<>();
            path.add(source);
            /*return this path and the value of 0 as the result*/
            return new ReachResult(0, path);
        }
        /*initialize the distances to positive infinity for all other nodes and 0 for the source*/
        initializeDistances(source);
        /*add the distance between the source user and itself (0.0) to the priority queue*/
        queue.add(new UserDistance(source, 0.0));
        while(!queue.isEmpty()){
            /*get the element with the highest priority from the queue (shortest distance)*/
            UserDistance current = queue.poll();
            /*get the user and distance associated with that UserDistance element*/
            User currentUser= current.getUser();
            /*check if the user we are on is the destination user*/
            if(currentUser.equals(destination)){
                /*if so, can exit the loop because we have reached the destination*/
                break;
            }
            double currentDistance= current.getDistance();
            double currentBest= distances.get(currentUser);
            /*if the current user node already exists in the list of distances, check if the current distance is
            longer than the stored distance*/
            /*if so, skip adding it*/
            if(currentDistance> distances.get(currentUser)){
                continue;
            }
            /*get the list of edges from the current user to other users*/
            List<Connection>edges = graph.getAdjacencyList().get(currentUser);
            /*check if there are no edges/connections*/
            if(edges==null){
                continue;
            }
            /*otherwise, check every connection from the current user to other users*/
            for(Connection edge : edges){
                User neighbor = edge.getDestination();
                double weight= edge.getDelayTime();
                /*calculate the new distance from the user node to the neighbor node by adding
                 the delay time to the new node*/
                double newDistance= currentBest +weight;
                /*if this new distance to the neighbor is shorter than the previous shortest distance found,
                update it to be the new shortest distance to the neighbor from the source user*/
                if(newDistance<distances.get(neighbor)){
                    distances.put(neighbor, newDistance);
                    /*add this connection between the two users to the map*/
                    /*enables program to rebuild the path later*/
                    previous.put(neighbor, currentUser);
                    /*add the UserDistance representing the connection between the source and the neighbor to
                    the priority queue*/
                    queue.add(new UserDistance(neighbor, newDistance));

                }
            }
        }
        /*check if the destination user was never reached*/
        /*if it wasn't reached, its distance will still be infinity*/
        if(distances.get(destination)== Double.POSITIVE_INFINITY){
            /*if so, return a result with a large value and an empty list*/
            return new ReachResult(Double.POSITIVE_INFINITY, new ArrayList<>());
        }
        /*otherwise, the destination user was reached, so reconstruct the path from source to destination*/
        List<User>path = reconstructPath(previous, destination);
        /*get the total amount of time the path takes*/
        double totalTime= distances.get(destination);
        /*return the result with the constructed path and the time it takes*/
        return new ReachResult(totalTime, path);
    }

    /**
     * method to reconstruct the shortest path found
     * @param previous the currently constructed path between users
     * @param destination the target audience member
     * @return a list of users representing the fastest path for content between a creator and an audience member
     */
    private List<User> reconstructPath(Map<User, User>previous, User destination){
        List<User>path = new ArrayList<>();
        User current= destination;

        /*work backwards from the destination user to the source to reconstruct the path*/
        while(current!=null){
            path.add(current);
            current= previous.get(current);
        }

        /*reverse the list order to return the path in order*/
        Collections.reverse(path);
        /*return the constructed path*/
        return path;
    }



}
