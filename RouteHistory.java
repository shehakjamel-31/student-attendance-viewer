import java.util.Stack;

public class RouteHistory {

    private Stack<String> history;

    public RouteHistory() {
        history = new Stack<>();
    }

    public void addRoute(String route) {
        history.push(route);
    }

    public void showHistory() {

        if(history.isEmpty()) {
            System.out.println("No Route History Found!");
            return;
        }

        System.out.println("\n ROUTE HISTORY");

        for(String route : history) {
            System.out.println(route);
        }
    }
}
