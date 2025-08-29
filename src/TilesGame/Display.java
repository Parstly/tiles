package TilesGame;
// @author Preston Quade
// Display class to visualize the game board using JavaFX


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

import java.awt.*;
import java.util.List;


public class Display extends Application {
    private static final int TILE_SIZE = 100;
    private static final int NUM_TILES = 30;

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage stage) {
        Board board = new Board(NUM_TILES);
        List<Tile> tiles = board.getTiles();

        int numRows = 3;
        int numCols = 4;

        GridPane grid = new GridPane();

        for (int i = 0; i < tiles.size(); i++) {
            Tile tile = tiles.get(i);
            TileLayer topLayer = tile.getLayers().isEmpty() ? null : tile.getLayers().get(0);

            StackPane tilePane = new StackPane();
            if (topLayer != null) {
                tilePane.getChildren().add(createShape(topLayer));
            }
            tilePane.getChildren().add(new Label(String.valueOf(tile.getTileNum())));
            int row = i / numCols;
            int col = i % numCols;
            tilePane.setOnMouseClicked(e -> {
                System.out.println("Clicked tile " + tile.getTileNum());
                // Add logic to handle tile selection and matching
            });
            grid.add(tilePane, col, row);
        }

        stage.setScene(new Scene(grid));
        stage.setTitle("Tiles Game");
        stage.show();
    }

    private javafx.scene.Node createShape(TileLayer layer) {
        Paint color = javafx.scene.paint.Color.valueOf(layer.getColor().name());
        switch (layer.getShape()) {
            case CIRCLE:
                return new Circle(TILE_SIZE / 2.5, color);
            case SQUARE:
                return new Rectangle(TILE_SIZE, TILE_SIZE, color);
            case TRIANGLE:
                Polygon triangle = new Polygon();
                triangle.getPoints().addAll(
                        0.0, (double) TILE_SIZE,
                        (double) TILE_SIZE / 2, 0.0,
                        (double) TILE_SIZE, (double) TILE_SIZE
                );
                triangle.setFill(color);
                return triangle;
            case RECTANGLE:
                return new Rectangle(TILE_SIZE, TILE_SIZE / 2, color);
            default:
                return new Label("?");
        }
    }
}
