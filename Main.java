import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Graph graph = new Graph();
        RouteHistory history = new RouteHistory();

        // Sample Data

        graph.addRoad("Museum", "Park", 5);
        graph.addRoad("Park", "Beach", 7);
        graph.addRoad("Museum", "Fort", 4);
        graph.addRoad("Fort", "Beach", 3);
        graph.addRoad("Beach", "Zoo", 6);

        int choice;

        do {

            System.out.println("\n TOURIST ROUTE RECOMMENDATION SYSTEM ");

            System.out.println("1. Add Tourist Spot");
            System.out.println("2. Connect Tourist Spots");
            System.out.println("3. Display Tourist Map");
            System.out.println("4. BFS Traversal");
            System.out.println("5. DFS Traversal");
            System.out.println("6. Find Shortest Route (Dijkstra)");
            System.out.println("7. View Route History");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            try {
                choice = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Please enter number only!");
                input.nextLine(); // buffer clear
                choice = 0;
            }

            switch(choice) {

                case 1:

                    System.out.print("Enter Spot Name: ");
                    String spot = input.nextLine();

                    graph.addSpot(spot);

                    System.out.println("Tourist Spot Added Successfully!");
                    break;

                case 2:

                    System.out.print("Source Spot: ");
                    String source = input.nextLine();

                    System.out.print("Destination Spot: ");
                    String destination = input.nextLine();

                    System.out.print("Distance (km): ");
                    int distance = input.nextInt();
                    input.nextLine();

                    graph.addRoad(source, destination, distance);

                    System.out.println("Road Added Successfully!");
                    break;

                case 3:

                    graph.displayMap();
                    break;

                case 4:

                    System.out.print("Enter Starting Spot: ");
                    String bfsStart = input.nextLine();

                    BFS.traverse(graph, bfsStart);

                    history.addRoute("BFS from " + bfsStart);

                    break;

                case 5:

                    System.out.print("Enter Starting Spot: ");
                    String dfsStart = input.nextLine();

                    DFS.traverse(graph, dfsStart);

                    history.addRoute("DFS from " + dfsStart);

                    break;

                case 6:

                    System.out.print("Enter Starting Spot: ");
                    String dijkstraStart = input.nextLine();

                    Dijkstra.shortestPath(graph, dijkstraStart);

                    history.addRoute("Dijkstra from " + dijkstraStart);

                    break;

                case 7:

                    history.showHistory();
                    break;

                case 8:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 8);

        input.close();
    }
}