 import java.util.*;

public class DFS {

    public static void traverse(Graph graph, String start) {

        if (!graph.containsSpot(start)) {
            System.out.println("Tourist Spot Not Found!");
            return;
        }

        Stack<String> stack = new Stack<>();
        HashSet<String> visited = new HashSet<>();

        stack.push(start);

        System.out.println("\nDFS Traversal:");

        while (!stack.isEmpty()) {

            String current = stack.pop();

            if (!visited.contains(current)) {

                visited.add(current);

                System.out.print(current + " -> ");

                for (Edge edge : graph.getMap().get(current)) {

                    stack.push(edge.getDestination());
                }
            }
        }

        System.out.println("END");
    }
}
