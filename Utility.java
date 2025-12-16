import java.io.IOException;
import java.util.*;


public class Utility {
    
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").toLowerCase().contains("windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (IOException | InterruptedException ex) {
            System.out.println("Error clearing screen: " + ex.getMessage());
        }
    }

    public static TaxiBookingSystem.Node findNode(String input) {
        List<TaxiBookingSystem.Node> nodes = TaxiBookingSystem.getNodes();
        
        try { 
            int index = Integer.parseInt(input) - 1;
            if (index >= 0 && index < nodes.size()) {
                return nodes.get(index);
            } else {
                System.out.println("Invalid index! Please enter a number between 1 and " + nodes.size());
                return null;
            }
        } 
        catch (NumberFormatException e) { // string - name
            for (TaxiBookingSystem.Node node : nodes) {
                if (node.name.equalsIgnoreCase(input)) {
                    return node;
                }
            }
            return null;
        }
    }
}