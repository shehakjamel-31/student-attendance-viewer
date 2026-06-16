import java.util.ArrayList;
import java.util.HashMap;

public class Graph {

    private HashMap<String, ArrayList<Edge>> map;

    public Graph() {
        map = new HashMap<>();
    }

    public void addSpot(String spot) {

        if (!map.containsKey(spot)) {
            map.put(spot, new ArrayList<>());
        }
    }

    public void addRoad(String source, String destination, int distance) {

        addSpot(source);
        addSpot(destination);

        map.get(source).add(new Edge(destination, distance));
        map.get(destination).add(new Edge(source, distance));
    }

    public HashMap<String, ArrayList<Edge>> getMap() {
        return map;
    }

    public boolean containsSpot(String spot) {
        return map.containsKey(spot);
    }

    public void displayMap() {

        System.out.println("\n TOURIST MAP");

        for (String place : map.keySet()) {

            System.out.print(place + " -> ");

            for (Edge edge : map.get(place)) {
                System.out.print(
                        edge.getDestination()
                                + "("
                                + edge.getDistance()
                                + "km) "
                );
            }

            System.out.println();
        }
    }
}