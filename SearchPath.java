import java.util.*;

public class SearchPath {

    private static List<TaxiBookingSystem.Node> getNodes() {
        return TaxiBookingSystem.getNodes();
    }
    
    private static List<TaxiBookingSystem.Edge> getEdges() {
        return TaxiBookingSystem.getEdges();
    }
    
    public static void searchPath(Scanner scanner) {
        System.out.println("-> Searching Path using Both BFS and Dijkstra's Algorithm");
        System.out.println("(Enter 'Q' to exit search path)");
        
        List<TaxiBookingSystem.Node> nodes = getNodes();
        
        if (nodes.size() < 2) {
            System.out.println("You need at least 2 nodes to search a path !");
            System.out.print("Press enter to continue...");
            scanner.nextLine();
            return;
        }

        System.out.println("Current nodes :");
        for (int i = 0; i < nodes.size(); i++) {
            System.out.println((i + 1) + ". " + nodes.get(i).name);
        }

        // get start node
        TaxiBookingSystem.Node start = null;
        boolean findStartNode = true;
        while (findStartNode){
            System.out.print("Enter start node name or index : ");
            String startInput = scanner.nextLine().trim();

            if(startInput.equalsIgnoreCase("Q")){
                System.out.println("Exiting search path menu");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                return;
            }

            if(startInput.isEmpty()){
                System.out.println("Node name cannot be empty !");
                continue;
            }

            start = Utility.findNode(startInput);
            if(start != null){
                findStartNode = false;
            }
            else {
                System.out.println("Node '" + startInput + "' does not exist !");
            }
        }

        // get destination node
        TaxiBookingSystem.Node destination = null;
        boolean findDestinationNode = true;
        while (findDestinationNode){
            System.out.print("Enter destination node name or index : ");
            String destInput = scanner.nextLine().trim();

            if(destInput.isEmpty()){
                System.out.println("Node name cannot be empty !");
                continue;
            }

            if (destInput.equalsIgnoreCase("Q")) {
                System.out.println("Exiting search path menu");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                return;
            }

            destination = Utility.findNode(destInput);
            if(destination == null){
                System.out.println("Node '" + destInput + "' does not exist !");
            }
            else if (destination == start) {
                System.out.println("Start and destination cannot be same !");
                destination = null;
            }
            else {
                findDestinationNode = false;
            }
        }
        Utility.clearScreen();
        System.out.println("Path found from '" + start.name + "' to '" + destination.name + "' in :\n");
        // Bfs
        System.out.println("-> Breadth First Search Algorithm (Shortest Hop Only)");
        List<TaxiBookingSystem.Node> bfsPath = bfsShortestPath(start, destination);
        if (bfsPath != null) {
            printPath(bfsPath);
            int bfsDistance = calculatePathDistance(bfsPath);
            System.out.println("Total hops: " + (bfsPath.size() - 1));
            System.out.println("Total distance: " + bfsDistance);
        } else {
            System.out.println("No path found from '" + start.name + "' to '" + destination.name + "'!");
        }

        // Dijkstra
        System.out.println("\n-> Dijkstra's Algorithm (Shortest Distance)");
        PathResult dijkstraResult = dijkstraShortestPath(start, destination);
        if (dijkstraResult != null) {
            printPath(dijkstraResult.path);
            System.out.println("Total hops: " + (dijkstraResult.path.size() - 1));
            System.out.println("Total distance: " + dijkstraResult.distance);
        } else {
            System.out.println("No path found from '" + start.name + "' to '" + destination.name + "'!");
        }
        
        System.out.println("\nPress enter to continue...");
        scanner.nextLine();
    }

    private static void printPath(List<TaxiBookingSystem.Node> path) {
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) {
                System.out.print(" -> ");
            }
            System.out.print(path.get(i).name);
        }
        System.out.println();
    }

    // class to store path result with distance
    private static class PathResult {
        List<TaxiBookingSystem.Node> path;
        int distance;
        
        PathResult(List<TaxiBookingSystem.Node> path, int distance) {
            this.path = path;
            this.distance = distance;
        }
    }
    
    // class for priority queue 
    private static class NodeDistance implements Comparable<NodeDistance> {
        TaxiBookingSystem.Node node;
        int distance;
        
        NodeDistance(TaxiBookingSystem.Node node, int distance) {
            this.node = node;
            this.distance = distance;
        }
        
        public int compareTo(NodeDistance other) {
            return Integer.compare(this.distance, other.distance);
        }
    }

    private static PathResult dijkstraShortestPath(TaxiBookingSystem.Node start, TaxiBookingSystem.Node destination) {
        List<TaxiBookingSystem.Edge> edges = getEdges();
        List<TaxiBookingSystem.Node> nodes = getNodes();
        
        // Initialize distances and previous nodes
        Map<TaxiBookingSystem.Node, Integer> distances = new HashMap<>();
        Map<TaxiBookingSystem.Node, TaxiBookingSystem.Node> previous = new HashMap<>();

        PriorityQueue<NodeDistance> pq = new PriorityQueue<>();
        Set<TaxiBookingSystem.Node> visited = new HashSet<>();
        
        // Set all distances to infinity except start node
        for (TaxiBookingSystem.Node node : nodes) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        pq.offer(new NodeDistance(start, 0));
        
        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            TaxiBookingSystem.Node currentNode = current.node;
            
            if (visited.contains(currentNode)) {
                continue;
            }
            
            visited.add(currentNode);
            
            // if found target alr
            if (currentNode == destination) {
                break;
            }
            
            // check all neighbours
            for (TaxiBookingSystem.Edge edge : edges) {
                TaxiBookingSystem.Node neighbor = null;
                
                if (edge.source == currentNode) {
                    neighbor = edge.destination;
                } else if (edge.destination == currentNode) {
                    neighbor = edge.source;
                }
                
                // if found valid neighbours for current node
                if (neighbor != null && !visited.contains(neighbor)) {
                    int newDistance = distances.get(currentNode) + edge.weight;
                    
                    if (newDistance < distances.get(neighbor)) {
                        distances.put(neighbor, newDistance);
                        previous.put(neighbor, currentNode);
                        pq.offer(new NodeDistance(neighbor, newDistance));
                    }
                }
            }
        }
        
        if (!distances.containsKey(destination) || distances.get(destination) == Integer.MAX_VALUE) {
            return null;
        }
        
        // Reconstruct path
        List<TaxiBookingSystem.Node> path = new ArrayList<>();
        TaxiBookingSystem.Node current = destination;
        
        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }
        
        return new PathResult(path, distances.get(destination));
    }

    private static List<TaxiBookingSystem.Node> bfsShortestPath(TaxiBookingSystem.Node start, TaxiBookingSystem.Node destination) {
        List<TaxiBookingSystem.Edge> edges = getEdges();
        
        // queue for bfs
        Queue<TaxiBookingSystem.Node> frontier = new LinkedList<>();
        frontier.add(start);
        // use map to track node that already visited
        Map<TaxiBookingSystem.Node, TaxiBookingSystem.Node> previous = new HashMap<>();
        Set<TaxiBookingSystem.Node> visited = new HashSet<>();
        visited.add(start);
        previous.put(start, null);
        
        boolean found = false;
        while (!frontier.isEmpty() && !found) {
            TaxiBookingSystem.Node current = frontier.poll();
            
            // get all near/neighbour nodes
            for (TaxiBookingSystem.Edge e : edges) {
                TaxiBookingSystem.Node neighbour = null;
                if (e.source == current) {
                    neighbour = e.destination;
                } else if (e.destination == current) {
                    neighbour = e.source;
                }
                
                // process unvisited neighbour nodes if found valid neighbour
                if (neighbour != null && !visited.contains(neighbour)) {
                    visited.add(neighbour);
                    previous.put(neighbour, current);
                    frontier.add(neighbour);
                    
                    if (neighbour == destination) {
                        found = true;
                        break;
                    }
                }
            }
        }
        
        if (!found) {
            return null;
        }
        
        List<TaxiBookingSystem.Node> path = new ArrayList<>();
        TaxiBookingSystem.Node current = destination;
        
        while (current != null) {
            path.add(0, current);
            current = previous.get(current);
        }
        return path;
    }

    private static int calculatePathDistance(List<TaxiBookingSystem.Node> path) {
        List<TaxiBookingSystem.Edge> edges = getEdges();
        int totalDistance = 0;
        
        for (int i = 0; i < path.size() - 1; i++) {
            TaxiBookingSystem.Node current = path.get(i);
            TaxiBookingSystem.Node next = path.get(i + 1);
            
            // get edge between nodes
            for (TaxiBookingSystem.Edge edge : edges) {
                if ((edge.source == current && edge.destination == next) || 
                    (edge.source == next && edge.destination == current)) {
                    totalDistance += edge.weight;
                    break;
                }
            }
        }

        return totalDistance;
    }
    
    private static boolean pathsEqual(List<TaxiBookingSystem.Node> path1, List<TaxiBookingSystem.Node> path2) {
        if (path1.size() != path2.size()) {
            return false;
        }
        
        for (int i = 0; i < path1.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                return false;
            }
        }
        
        return true;
    }
}