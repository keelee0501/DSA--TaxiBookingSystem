import java.util.*;

public class Operation {
    
    // Get references to the static lists from TaxiBookingSystem
    private static List<TaxiBookingSystem.Node> getNodes() {
        return TaxiBookingSystem.getNodes();
    }
    
    private static List<TaxiBookingSystem.Edge> getEdges() {
        return TaxiBookingSystem.getEdges();
    }

    public static void modifyGraph(Scanner scanner){
        boolean backToMain = false;
        while(!backToMain){
            Utility.clearScreen();
            TaxiBookingSystem.displayMainHeader();
            System.out.println("-> Modify Graph");
            System.out.println("(1) Add Node");
            System.out.println("(2) Remove Node");
            System.out.println("(3) Add Edge");
            System.out.println("(4) Remove Edge");
            System.out.println("(0) Back to Main Menu");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()){
                System.out.println("Invalid input , please enter number '1' to '4' or '0' to return main menu");
                scanner.nextLine();
                System.out.print("Press enter to try again...");
                scanner.nextLine();
                continue;
            }

            int optionModifyGraph = scanner.nextInt();
            scanner.nextLine();

            switch (optionModifyGraph) {
                case 1:
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    addNode(scanner);
                    break;

                case 2:
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    removeNode(scanner);
                    break;

                case 3:
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    addEdge(scanner);
                    break;
                    
                case 4:
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    removeEdge(scanner);
                    break;

                case 0:
                    backToMain = true;
                    break;

                default:
                    System.out.println("Invalid input , please enter number '1' to '4' or '0' to return main menu");
                    System.out.print("Press enter to try again...");
                    scanner.nextLine();
            }
        }
    }

    private static void addNode(Scanner scanner) {
        System.out.println("-> Add Node (Enter 'Q' to exit add node)");
        boolean stillAddNodes = true;
        List<TaxiBookingSystem.Node> nodes = getNodes();

        while (stillAddNodes) {
            System.out.print("Enter node name : ");
            String nodeName = scanner.nextLine().trim();

            if (nodeName.isEmpty()) {
                System.out.println("Node's name cannot be empty !");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                continue;
            }

            // exit add node function
            if (nodeName.equalsIgnoreCase("Q")) { 
                System.out.println("Exiting add node menu");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                break;
            }

            // check if the node already exists
            boolean nodeExists = false;
            for (TaxiBookingSystem.Node n : nodes) {
                if (n.name.equalsIgnoreCase(nodeName)) {
                    System.out.println("Node '" + nodeName + "' already exists !");
                    nodeExists = true;
                    break;
                }
            }

            if (!nodeExists) {
                nodes.add(new TaxiBookingSystem.Node(nodeName));
                System.out.println("Node '" + nodeName + "' added successfully !");
            }

            while (true) {
                System.out.print("Continue add nodes? (Y/N) : ");
                String continueAddNodes = scanner.nextLine().trim();

                if (continueAddNodes.equalsIgnoreCase("N")) {
                    stillAddNodes = false;
                    break;
                } 
                else if (continueAddNodes.equalsIgnoreCase("Y")) {
                    break;
                } 
                else {
                    System.out.println("Invalid input, please try again...");
                }
            }
        }
    }

    private static void removeNode(Scanner scanner) {
        System.out.println("-> Remove Node (Enter 'Q' to exit remove node)");
        boolean stillRemoveNodes = true;
        List<TaxiBookingSystem.Node> nodes = getNodes();
        List<TaxiBookingSystem.Edge> edges = getEdges();
        
        while (stillRemoveNodes) {
            if (nodes.isEmpty()) {
                System.out.println("There is no nodes available to remove");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                break;
            }

            System.out.println("Current nodes :");
            for (int i = 0; i < nodes.size(); i++) {
                System.out.println((i + 1) + ". " + nodes.get(i).name);
            }
            System.out.print("Enter node's name or index to remove : ");
            String nodeRemoving = scanner.nextLine().trim();

            if (nodeRemoving.isEmpty()) {
                System.out.println("Input cannot be empty !");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                Utility.clearScreen();
                TaxiBookingSystem.displayMainHeader();
                continue;
            }

            if (nodeRemoving.equalsIgnoreCase("Q")) { 
                System.out.println("Exiting remove node menu");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                break;
            }

            TaxiBookingSystem.Node targetNode = Utility.findNode(nodeRemoving);
            if (targetNode != null) {
                while (true) {
                    System.out.print("Are you sure you want to remove node '" + targetNode.name + "'? (Y/N) : ");
                    String confirmRemove = scanner.nextLine().trim();

                    if (confirmRemove.equalsIgnoreCase("Y")) {
                        String removedNodeName = targetNode.name;
                        nodes.remove(targetNode);

                        // remove connected edge
                        edges.removeIf(edge ->
                            edge.source.name.equalsIgnoreCase(removedNodeName) ||
                            edge.destination.name.equalsIgnoreCase(removedNodeName)
                        );

                        System.out.println("Node '" + removedNodeName + "' removed successfully!");
                        break;
                    } 

                    else if (confirmRemove.equalsIgnoreCase("N")) {
                        System.out.println("Removal cancelled");
                        break;
                    } 
                    else {
                        System.out.println("Invalid input, please try again...");
                    }
                }
            }
            else{
                System.out.println("Node '" + nodeRemoving + "' does not exist!");
            }

            while (true) {
                System.out.print("Continue remove nodes? (Y/N) : ");
                String continueRemoveNodes = scanner.nextLine().trim();

                if (continueRemoveNodes .equalsIgnoreCase("N")) {
                    stillRemoveNodes = false;
                    break;
                } 
                else if (continueRemoveNodes .equalsIgnoreCase("Y")) {
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    break;
                } 
                else {
                    System.out.println("Invalid input, please try again...");
                }
            }
        }
    }

    private static void addEdge(Scanner scanner) {
        List<TaxiBookingSystem.Node> nodes = getNodes();
        List<TaxiBookingSystem.Edge> edges = getEdges();
        
        if (nodes.size() < 2) {
            System.out.println("You must require at least 2 nodes to add an edge !");
            System.out.print("Press enter to continue...");
            scanner.nextLine();
            return;
        }

        System.out.println("-> Add Edge (Enter 'Q' to exit add edge)");
        boolean stillAddEdges = true;

        while (stillAddEdges) {
            System.out.println("Current nodes :");
            for (int i = 0; i < nodes.size(); i++) {
                System.out.println((i + 1) + ". " + nodes.get(i).name);
            }

            // get source node
            TaxiBookingSystem.Node source = null;
            while (source == null) {
                System.out.print("Enter source node name or index : ");
                String sourceInput = scanner.nextLine().trim();

                if (sourceInput.equalsIgnoreCase("Q")) {
                    System.out.println("Exiting add edge menu");
                    System.out.print("Press enter to continue...");
                    scanner.nextLine();
                    return;
                }

                if (sourceInput.isEmpty()) {
                    System.out.println("Node name cannot be empty!");
                    continue;
                }

                source = Utility.findNode(sourceInput);
                if (source == null) {
                    System.out.println("Node '" + sourceInput + "' does not exist!");
                }
            }

            // get dest node
            TaxiBookingSystem.Node destination = null;
            while (destination == null) {
                System.out.print("Enter destination node name or index : ");
                String destInput = scanner.nextLine().trim();

                if (destInput.equalsIgnoreCase("Q")) {
                    System.out.println("Exiting add edge menu");
                    System.out.print("Press enter to continue...");
                    scanner.nextLine();
                    return;
                }

                if (destInput.isEmpty()) {
                    System.out.println("Node name cannot be empty!");
                    continue;
                }

                destination = Utility.findNode(destInput);
                if (destination == null) {
                    System.out.println("Node '" + destInput + "' does not exist!");
                } 
                else if (destination == source) {
                    System.out.println("Source and destination cannot be the same!");
                    destination = null;
                }
            }

            // check if edge already exists or not
            boolean edgeExists = false;
            for (TaxiBookingSystem.Edge e : edges) {
                if ((e.source == source && e.destination == destination) || (e.source == destination && e.destination == source)) {
                    System.out.println("Edge between '" + source.name + "' and '" + destination.name + "' already exists !");
                    edgeExists = true;
                    break;
                }
            }

            if (!edgeExists) {
                // get value of the edge (distance)
                int weight = 0;
                while (weight <= 0) {
                    System.out.print("Enter edge's weight (distance) : ");
                    String weightInput = scanner.nextLine().trim();

                    if (weightInput.equalsIgnoreCase("Q")) {
                        System.out.println("Exiting add edge menu");
                        System.out.print("Press enter to continue...");
                        scanner.nextLine();
                        return;
                    }

                    try {
                        weight = Integer.parseInt(weightInput);
                        if (weight <= 0) {
                            System.out.println("Weight must have a value that greater than 0 !");
                        }
                    } 
                    catch (NumberFormatException e) {
                        System.out.println("Invalid input ! Weight must be a number...");
                    }
                }

                edges.add(new TaxiBookingSystem.Edge(source, destination, weight));
                edges.add(new TaxiBookingSystem.Edge(destination, source, weight));
                System.out.println("Edge between '" + source.name + "' and '" + destination.name + "' added successfully with " + weight + " distance !");
            }

            while (true) {
                System.out.print("Continue add edges? (Y/N) : ");
                String continueAddEdges = scanner.nextLine().trim();

                if (continueAddEdges.equalsIgnoreCase("N")) {
                    stillAddEdges = false;
                    break;
                } 
                else if (continueAddEdges.equalsIgnoreCase("Y")) {
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    break;
                } 
                else {
                    System.out.println("Invalid input , please try again...");
                }
            }
        }
    }

    private static void removeEdge(Scanner scanner) {
        System.out.println("-> Remove Edge (Enter 'Q' to exit remove edge)");
        boolean stillRemoveEdges = true;
        List<TaxiBookingSystem.Node> nodes = getNodes();
        List<TaxiBookingSystem.Edge> edges = getEdges();
        
        while (stillRemoveEdges) {
            if (edges.isEmpty()) {
                System.out.println("There are no edges available to remove");
                System.out.print("Press enter to continue...");
                scanner.nextLine();
                break;
            }

            System.out.println("Current nodes :");
            for (int i = 0; i < nodes.size(); i++) {
                System.out.println((i + 1) + ". " + nodes.get(i).name);
            }

            // get source node
            TaxiBookingSystem.Node source = null;
            while (source == null) {
                System.out.print("Enter source node name or index : ");
                String sourceInput = scanner.nextLine().trim();

                if (sourceInput.equalsIgnoreCase("Q")) {
                    System.out.println("Exiting remove edge menu");
                    System.out.print("Press enter to continue...");
                    scanner.nextLine();
                    return;
                }

                if (sourceInput.isEmpty()) {
                    System.out.println("Node name cannot be empty !");
                    continue;
                }

                source = Utility.findNode(sourceInput);
                if (source == null) {
                    System.out.println("Node '" + sourceInput + "' does not exist !");
                }
            }

            // get destination node
            TaxiBookingSystem.Node destination = null;
            while (destination == null) {
                System.out.print("Enter destination node name or index : ");
                String destInput = scanner.nextLine().trim();

                if (destInput.equalsIgnoreCase("Q")) {
                    System.out.println("Exiting remove edge menu");
                    System.out.print("Press enter to continue...");
                    scanner.nextLine();
                    return;
                }

                if (destInput.isEmpty()) {
                    System.out.println("Node name cannot be empty !");
                    continue;
                }

                destination = Utility.findNode(destInput);
                if (destination == null) {
                    System.out.println("Node '" + destInput + "' does not exist!");
                } 
                else if (destination == source) {
                    System.out.println("Source and destination cannot be the same!");
                    destination = null;
                }
            }

            // Check if edge exists
            boolean edgeExists = false;
            for (TaxiBookingSystem.Edge edge : edges) {
                if ((edge.source == source && edge.destination == destination) || 
                    (edge.source == destination && edge.destination == source)) {
                    edgeExists = true;
                    break;
                }
            }

            if (edgeExists) {
                while (true) {
                    System.out.print("Are you sure you want to remove edge between '" + source.name + "' and '" + destination.name + "'? (Y/N): ");
                    String confirmRemove = scanner.nextLine().trim();

                    if (confirmRemove.equalsIgnoreCase("Y")) {
                        removeEdgesSolution(source, destination);
                        System.out.println("Edge between '" + source.name + "' and '" + destination.name + "' removed successfully!");
                        break;
                    } 
                    else if (confirmRemove.equalsIgnoreCase("N")) {
                        System.out.println("Removal cancelled");
                        break;
                    } 
                    else {
                        System.out.println("Invalid input, please try again...");
                    }
                }
            } 
            
            else {
                System.out.println("No edge found between '" + source.name + "' and '" + destination.name + "'!");
            }

            while (true) {
                System.out.print("Continue remove edges? (Y/N): ");
                String continueRemoveEdges = scanner.nextLine().trim();

                if (continueRemoveEdges.equalsIgnoreCase("N")) {
                    stillRemoveEdges = false;
                    break;
                } else if (continueRemoveEdges.equalsIgnoreCase("Y")) {
                    Utility.clearScreen();
                    TaxiBookingSystem.displayMainHeader();
                    break;
                } else {
                    System.out.println("Invalid input, please try again...");
                }
            }
        }
    }

    private static void removeEdgesSolution(TaxiBookingSystem.Node a , TaxiBookingSystem.Node b) {
        List<TaxiBookingSystem.Edge> edges = getEdges();
        edges.removeIf(edge ->
            (edge.source == a && edge.destination == b) ||
            (edge.source == b && edge.destination == a)
        );
    }
}