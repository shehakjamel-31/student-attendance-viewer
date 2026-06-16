 import java.util.HashMap;

public class Dijkstra {

    public static void shortestPath(Graph graph, String source) {

        if (!graph.containsSpot(source)) {
            System.out.println("Tourist Spot Not Found!");
            return;
        }

        HashMap<String, Integer> distance = new HashMap<>();

        for (String place : graph.getMap().keySet()) {
            distance.put(place, 9999);
        }

        distance.put(source, 0);

        for (String current : graph.getMap().keySet()) {

            for (Edge edge : graph.getMap().get(current)) {

                if (distance.get(current) != 9999) {

                    int newDistance =
                            distance.get(current) + edge.getDistance();

                    if (newDistance < distance.get(edge.getDestination())) {

                        distance.put(
                                edge.getDestination(),
                                newDistance
                        );
                    }
                }
            }
        }

        System.out.println("\nShortest Distances From " + source);

        for (String place : distance.keySet()) {

            System.out.println(
                    source + " -> " +
                            place + " = " +
                            distance.get(place) + " km"
            );
        }
    }
}
