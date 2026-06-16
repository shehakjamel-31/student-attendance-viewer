import java.util.*;

public class BFS {

    public static void traverse(Graph graph, String start) {

        if (!graph.containsSpot(start)) {
            System.out.println("Tourist Spot Not Found!");
            return;
        }

        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        System.out.println("\nBFS Traversal:");

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.print(current + " -> ");

            for (Edge edge : graph.getMap().get(current)) {

                String neighbor = edge.getDestination();

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println("END");
    }
}
