import java.util.*;

public class TaxiBookingSystem {

    private static List<Node> nodes = new ArrayList<>();
    private static List<Edge> edges = new ArrayList<>();
    
    public static class Node {
        String name;
        
        Node(String name) {
            this.name = name;
        }
    }
    
    public static class Edge {
        Node source;
        Node destination;
        int weight;
        
        public Edge(Node source, Node destination, int weight) {
            this.source = source;
            this.destination = destination;
            this.weight = weight;
        }
    }

    // Getter methods for accessing nodes and edges from other classes
    public static List<Node> getNodes() {
        return nodes;
    }
    
    public static List<Edge> getEdges() {
        return edges;
    }

    public static void displayMainHeader(){
        System.out.println("  ____      _         ____           _     ");
        System.out.println(" / ___|___ | | _____ / ___|_ __ __ _| |__  ");
        System.out.println("| |   / _ \\| |/ / _ \\ |  _| '__/ _` | '_ \\ ");
        System.out.println("| |__| (_) |   <  __/ |_| | | | (_| | |_) |");
        System.out.println(" \\____\\___/|_|\\_\\___|\\____|_|  \\__,_|_.__/ ");
        System.out.println("-------------------------------------------");
    }

    public static void displayMainMenu(){
        Utility.clearScreen();
        displayMainHeader();
        System.out.println("Welcome to Setapak Coke Grab !");
        System.out.println("(1) Modify graph");
        System.out.println("(2) Search for a path");
        System.out.println("(3) View all the route in graph");
        System.out.println("(0) Exit");
        System.out.print("Choose a option : ");
    }

    public static void main(String[] args){
        initialSampleData();
        Scanner scanner = new Scanner(System.in);
        displayMainMenu();
        processTaxiBookingSystem(scanner);
    }

    public static void processTaxiBookingSystem(Scanner scanner){
        while(true){
            if (!scanner.hasNextInt()){
                System.out.println("Invalid input , please enter number '1' to '3' or '0' to exit");
                scanner.nextLine();
                System.out.print("Press enter to try again...");
                scanner.nextLine();
                displayMainMenu();
                continue;
            }

            int optionMain = scanner.nextInt();
            scanner.nextLine();
            
            switch (optionMain) {
                case 1:
                    Utility.clearScreen();
                    displayMainHeader();
                    Operation.modifyGraph(scanner);
                    displayMainMenu();
                    break;
                    
                case 2:
                    Utility.clearScreen();
                    displayMainHeader();
                    SearchPath.searchPath(scanner);
                    displayMainMenu();
                    break;

                case 3:
                    Utility.clearScreen();  
                    launchGraph(scanner); 
                    displayMainMenu();
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    System.exit(0);

                default:
                    System.out.println("Invalid input , please enter number '1' to '3' or '0' to exit");
                    System.out.print("Press enter to try again...");
                    scanner.nextLine();
                    displayMainMenu();
            }   
        }
    }

    private static void initialSampleData() {
        // initialise data
        nodes.add(new Node("KL East Mall"));
        nodes.add(new Node("Setapak Central"));
        nodes.add(new Node("Columbia Hospital"));
        nodes.add(new Node("KFC Setapak"));
        nodes.add(new Node("MCD Setapak"));
        nodes.add(new Node("East Campus"));
        nodes.add(new Node("TARUMT Arena"));
        
        Node KLEastMall = nodes.get(0);
        Node SetapakCentral = nodes.get(1);
        Node ColumbiaHospital = nodes.get(2);
        Node KFCSetapak = nodes.get(3);
        Node MCDSetapak = nodes.get(4);
        Node EastCampus = nodes.get(5);
        Node TARUMTArena = nodes.get(6);
        
        edges.add(new Edge(KLEastMall, SetapakCentral, 5));
        edges.add(new Edge(SetapakCentral, KLEastMall, 5));
        
        edges.add(new Edge(SetapakCentral, ColumbiaHospital, 7));
        edges.add(new Edge(ColumbiaHospital, SetapakCentral, 7));

        edges.add(new Edge(KFCSetapak,MCDSetapak , 9));
        edges.add(new Edge(MCDSetapak,KFCSetapak , 9));

        edges.add(new Edge(EastCampus,TARUMTArena , 8));
        edges.add(new Edge(TARUMTArena,EastCampus , 8));

        edges.add(new Edge(MCDSetapak,EastCampus , 4));
        edges.add(new Edge(EastCampus,MCDSetapak , 4));

        edges.add(new Edge(TARUMTArena,KFCSetapak , 6));
        edges.add(new Edge(KFCSetapak, TARUMTArena, 6));

        edges.add(new Edge(TARUMTArena,KLEastMall , 6));
        edges.add(new Edge(KLEastMall, TARUMTArena, 6));

        edges.add(new Edge(SetapakCentral, KFCSetapak, 10));
        edges.add(new Edge(KFCSetapak, SetapakCentral, 10));

        edges.add(new Edge(ColumbiaHospital, EastCampus, 12));
        edges.add(new Edge(EastCampus, ColumbiaHospital, 12));
    }

    public static void launchGraph(Scanner scanner) {
        if (nodes.isEmpty()) {
            System.out.println("There is no any nodes inside the graph !");
            System.out.print("Press enter to continue...");
            scanner.nextLine();
        } 
        else {
            GraphVisualise.initGraphData(nodes, edges);
            if (!GraphVisualise.isRunning()) {
                GraphVisualise.launchVisualization();
            } 
            else {
                GraphVisualise.updateGraph(nodes, edges);
            }
        }
    }
}