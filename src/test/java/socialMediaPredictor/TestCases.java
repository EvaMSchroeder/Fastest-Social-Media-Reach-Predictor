package socialMediaPredictor;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCases {
    @Test
    public void testSourceEqualsDestination(){
        SocialGraph graph = new SocialGraph();

        User Bob= new User("Bob");
        graph.addUser(Bob);

        Predictor predictor = new Predictor(graph);

        ReachResult result= predictor.findFastestPath(Bob, Bob);

        /*make sure that the total time is 0, since the source is also the destination*/
        assertEquals(0, result.getTotalTime());
        /*make sure the path has a length of 1, since there is only one node*/
        assertEquals(1, result.getPath().size());
        /*make sure that Bob is the one user in the path*/
        assertEquals(Bob, result.getPath().get(0));
    }
    /*test for a path with only one connection between source and destination*/
    @Test
    public void testDirectConnection() {
        SocialGraph graph = new SocialGraph();
        User thingOne = new User("ThingOne");
        User thingTwo = new User("ThingTwo");

        graph.addUser(thingOne);
        graph.addUser(thingTwo);
        graph.addConnection(thingOne, thingTwo, 5);

        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(thingOne, thingTwo);

        /*check that total time is 5, the weight we gave the edge*/
        assertEquals(5.0, result.getTotalTime());
        /*make sure that the path has 2 nodes, thingOne and thingTwo*/
        assertEquals(2, result.getPath().size());
        /*check that thingOne is the first in the path*/
        assertEquals(thingOne, result.getPath().get(0));
        /*check that thingTwo is the second in the path*/
        assertEquals(thingTwo, result.getPath().get(1));
    }

    /*test for a path that requires multiple connections*/
    @Test
    public void testMultipleUserPath(){
        SocialGraph graph = new SocialGraph();

        User adam = new User("Adam");
        User bob = new User("Bob");
        User charles = new User("Charles");

        graph.addUser(adam);
        graph.addUser(bob);
        graph.addUser(charles);

        graph.addConnection(adam, bob, 2);
        graph.addConnection(bob, charles, 3);

        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(adam, charles);

        /*total amount of time should be 2+3=5*/
        assertEquals(5.0, result.getTotalTime());
        /*path should contain three users*/
        assertEquals(3, result.getPath().size());
        /*verify that the path goes from adam to bob to charles*/
        assertEquals(adam, result.getPath().get(0));
        assertEquals(bob, result.getPath().get(1));
        assertEquals(charles, result.getPath().get(2));

    }
    /*test that the algorithm chooses the fastest path, not the path with the fewest connections*/
    @Test
    public void testChooseShortestPath() {
        SocialGraph graph = new SocialGraph();
        User abby = new User("Abby");
        User blue = new User("Blue");
        User cam = new User("Cam");
        graph.addUser(abby);
        graph.addUser(blue);
        graph.addUser(cam);

        /*shortest path should take 10*/
        graph.addConnection(abby, cam, 10);
        /*longer path should take 5*/
        graph.addConnection(abby, blue, 2);
        graph.addConnection(blue, cam, 3);

        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(abby, cam);

        /*check that algorithm chooses longer path with length 5*/
        assertEquals(5.0, result.getTotalTime());
        /*fastest path should contain 3 users*/
        assertEquals(3, result.getPath().size());
        /*check that it took the path from Abby to Bob to Cam*/
        assertEquals(abby, result.getPath().get(0));
        assertEquals(blue, result.getPath().get(1));
        assertEquals(cam, result.getPath().get(2));
    }
    /*test when no path exists between users*/
    @Test
    public void testNoPath(){
        SocialGraph graph = new SocialGraph();
        User annie = new User("Annie");
        User billie = new User("Billie");
        User carol = new User("Carol");

        graph.addUser(annie);
        graph.addUser(billie);
        graph.addUser(carol);

        /*Annie can reach Billie but not Carol*/
        graph.addConnection(annie, billie, 2);
        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(annie, carol);

        /*total time should be infinity since Annie can't ever reach Carol*/
        assertEquals(Double.POSITIVE_INFINITY, result.getTotalTime());
        /*the path should be empty*/
        assertTrue(result.getPath().isEmpty());

    }

    /*test that algorithm handles cycles correctly*/
    @Test
    public void testCycles(){
        SocialGraph graph = new SocialGraph();
        User a = new User("A");
        User b = new User("B");
        User c = new User("C");

        graph.addUser(a);
        graph.addUser(b);
        graph.addUser(c);

        /*create a cycle*/
        graph.addConnection(a,b,1);
        graph.addConnection(b,c,1);
        graph.addConnection(c,a,1);

        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(a,c);

        /*fastest path should take 1+1=2*/
        assertEquals(2.0, result.getTotalTime());
        /*path should contain 3 users*/
        assertEquals(3, result.getPath().size());
        /*verify that the path goes from a to b to c*/
        assertEquals(a, result.getPath().get(0));
        assertEquals(b, result.getPath().get(1));
        assertEquals(c, result.getPath().get(2));

    }
    /*test when multiple paths have the same total time*/
    @Test
    public void testEqualPaths() {
        SocialGraph graph = new SocialGraph();
        User a = new User("A");
        User b = new User("B");
        User c = new User("C");
        User d = new User("D");
        graph.addUser(a);
        graph.addUser(b);
        graph.addUser(c);
        graph.addUser(d);

        /*first path A to B to D*/
        graph.addConnection(a, b, 2);
        graph.addConnection(b, d, 3);

        /*second path A to C to D*/
        graph.addConnection(a, c, 1);
        graph.addConnection(c, d, 4);

        Predictor predictor = new Predictor(graph);
        ReachResult result = predictor.findFastestPath(a, d);

        /*both paths take 5, so total time should be 5*/
        assertEquals(5.0, result.getTotalTime());
        /*path should contain 3 users either way*/
        assertEquals(3, result.getPath().size());
        /*check that the source is a and the destination is d*/
        assertEquals(a, result.getPath().get(0));
        assertEquals(d, result.getPath().get(2));
        /*either b or c in the middle*/
        User middle = result.getPath().get(1);
        assertTrue(middle.equals(b) || middle.equals(c));
    }

    /*test that predictor can be used multiple times without retaining information from previous searches*/
    @Test
    public void testMultipleSearches(){
        SocialGraph graph = new SocialGraph();
        User a = new User("A");
        User b = new User("B");
        User c = new User("C");
        graph.addConnection(a,b,2);
        graph.addConnection(b,c,3);
        graph.addConnection(a,c,10);
        Predictor predictor = new Predictor(graph);
        /*first search is from a to c*/
        ReachResult resultOne = predictor.findFastestPath(a,c);
        assertEquals(5.0, resultOne.getTotalTime());
        assertEquals(3, resultOne.getPath().size());
        /*second search is from a to b*/
        ReachResult resultTwo= predictor.findFastestPath(a,b);
        assertEquals(2.0, resultTwo.getTotalTime());
        assertEquals(2, resultTwo.getPath().size());
        assertEquals(a, resultTwo.getPath().get(0));
        assertEquals(b, resultTwo.getPath().get(1));
        /*third search is b to a*/
        ReachResult resultThree = predictor.findFastestPath(b,a);
        /*there is no path backwards from b to a*/
        assertEquals(Double.POSITIVE_INFINITY, resultThree.getTotalTime());
        assertTrue(resultThree.getPath().isEmpty());

    }

    /*test for a larger network of people*/
    @Test
    public void testLargeSocialNetwork() {

        User alice = new User("Alice");
        User bob = new User("Bob");
        User charlie = new User("Charlie");
        User david = new User("David");
        User emma = new User("Emma");
        User frank = new User("Frank");
        User grace = new User("Grace");
        User hannah = new User("Hannah");

        SocialGraph graph = new SocialGraph();

        // Add users
        graph.addUser(alice);
        graph.addUser(bob);
        graph.addUser(charlie);
        graph.addUser(david);
        graph.addUser(emma);
        graph.addUser(frank);
        graph.addUser(grace);
        graph.addUser(hannah);

        // Alice's connections
        graph.addConnection(alice, bob, 4);
        graph.addConnection(alice, charlie, 1);
        graph.addConnection(alice, grace, 30);

        // Charlie's connections
        graph.addConnection(charlie, bob, 1);
        graph.addConnection(charlie, emma, 7);
        graph.addConnection(charlie, hannah, 4);

        // Bob's connections
        graph.addConnection(bob, david, 2);

        // David's connections
        graph.addConnection(david, emma, 1);
        graph.addConnection(david, frank, 8);

        // Emma's connections
        graph.addConnection(emma, frank, 3);

        // Frank's connections
        graph.addConnection(frank, grace, 2);

        // Hannah's connections
        graph.addConnection(hannah, grace, 20);

        PredictorProblem predictorProblem = new PredictorProblem(graph, alice, grace);

        ReachResult result = predictorProblem.solve();

        // check that it takes the path that gives a value of 10*/
        assertEquals(10.0, result.getTotalTime());
        /*create a list containing the path that should be taken*/
        ArrayList<User> expectedPath= new ArrayList<>();
        expectedPath.add(alice);
        expectedPath.add(charlie);
        expectedPath.add(bob);
        expectedPath.add(david);
        expectedPath.add(emma);
        expectedPath.add(frank);
        expectedPath.add(grace);
        /*check that the path constructed by the algorithm is this ideal path*/
        assertEquals(expectedPath, result.getPath());
        System.out.println(result);

    }


}