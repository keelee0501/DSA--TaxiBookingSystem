import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class GraphVisualise extends Application {
    
    private static List<TaxiBookingSystem.Node> nodes;
    private static List<TaxiBookingSystem.Edge> edges;
    
    private static final int NODE_RADIUS = 55;
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    
    private static GraphVisualise instance;
    private static Stage primaryStage;
    private static boolean isRunning = false;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        GraphVisualise.instance = this;
        isRunning = true;

        primaryStage.setTitle("CokeGrab's Taxi Booking System - Graph Operation");
        drawGraph();
    }
    
    private void drawGraph() {
        Pane pane = new Pane();
        pane.setPrefSize(WINDOW_WIDTH, WINDOW_HEIGHT); // set the pane have same size with wondow
        
        List<Point> nodePositions = calculateNodePosition();
        
        // draw edge (lineup) with weight
        for (TaxiBookingSystem.Edge e : edges) {
            int sourceIndex = nodes.indexOf(e.source);
            int destIndex = nodes.indexOf(e.destination);
            
            if (sourceIndex >= 0 && destIndex >= 0) {
                Point sourcePosition = nodePositions.get(sourceIndex);
                Point destPosition = nodePositions.get(destIndex);
                
                // line between edge
                Line line = new Line(sourcePosition.x, sourcePosition.y, destPosition.x, destPosition.y);
                line.setStroke(Color.CORAL);
                line.setStrokeWidth(1);
                pane.getChildren().add(line);
                
                // display weight between two edge
                double midX = (sourcePosition.x + destPosition.x) / 2;
                double midY = (sourcePosition.y + destPosition.y) / 2;
                Text weightText = new Text(midX, midY, String.valueOf(e.weight));
                weightText.setFill(Color.BLACK);
                weightText.setStyle("-fx-font-weight: bold; -fx-font-size: 14;");
                pane.getChildren().add(weightText);
            }
        }
        
        // draw node
        for (int i = 0; i < nodes.size(); i++) {
            Point position = nodePositions.get(i);
            TaxiBookingSystem.Node node = nodes.get(i);
            
            // create circle name by node
            Circle circle = new Circle(position.x, position.y, NODE_RADIUS);
            circle.setFill(Color.ORANGE);
            circle.setStroke(Color.CORAL);
            circle.setStrokeWidth(3);
            pane.getChildren().add(circle);
            
            // assign node name
            Text text = new Text(position.x - 35, position.y + 5, node.name);
            text.setFill(Color.BLACK);
            text.setStyle("-fx-font-weight: bold;");
            pane.getChildren().add(text);
        }
    
        Scene scene = new Scene(pane, WINDOW_WIDTH, WINDOW_HEIGHT);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    
    private List<Point> calculateNodePosition() {
        List<Point> positions = new ArrayList<>();
        int centerX = WINDOW_WIDTH / 2;
        int centerY = WINDOW_HEIGHT / 2;
        int radius = Math.min(WINDOW_WIDTH, WINDOW_HEIGHT) / 3;
        
        for (int i = 0; i < nodes.size(); i++) {
            double angle = 2 * Math.PI * i / nodes.size();
            int x = centerX + (int)(radius * Math.cos(angle));
            int y = centerY + (int)(radius * Math.sin(angle));
            positions.add(new Point(x, y));
        }
        
        return positions;
    }
    
    private static class Point {
        int x, y;
        Point(int x , int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    public static void launchVisualization() {
        if (instance == null) {
            new Thread(() -> {
                try {
                    Application.launch(GraphVisualise.class);
                } catch (Exception e) {
                    System.out.println("Error launching graph visualization: " + e.getMessage());
                }
            }).start();
        } else {
            updateGraph(nodes, edges);
        }
    }

    public static void initGraphData(List<TaxiBookingSystem.Node> nodeList, List<TaxiBookingSystem.Edge> edgeList) {
        nodes = new ArrayList<>(nodeList);
        edges = new ArrayList<>(edgeList);
    }

    public static void updateGraph(List<TaxiBookingSystem.Node> nodeList, List<TaxiBookingSystem.Edge> edgeList) {
        if (instance != null) {
            Platform.runLater(() -> {
                nodes = new ArrayList<>(nodeList);
                edges = new ArrayList<>(edgeList);
                instance.drawGraph();
            });
        }
    }

    public static boolean isRunning() {
        return isRunning;
    }

    @Override
    public void stop() throws Exception {
        isRunning = false;
        super.stop();
    }
}