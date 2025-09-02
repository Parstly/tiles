/**
 *
 * @author Preston Quade
 * Display class handles the GUI for the Tiles Game using JavaFX.
 * It displays the game board, manages user interactions, and updates the game state.
 * It includes methods to create shapes, handle tile clicks, and update streak labels.
 *
 */

package TilesGame;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Polygon;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;


public class Display extends Application {
    private static final int TILE_SIZE = 100;
    private static final int NUM_TILES = 30;
    private GameLoop gameLoop;

    private Text currentStreakLabel;
    private Text longestStreakLabel;

    private StackPane selectedTilePane = null;
    private Tile selectedTile = null;

    public static void main(String[] args) {
        launch(args);
    }

    /**
     * The main entry point for all JavaFX applications. The start method is called after the init method has returned,
     * and after the system is ready for the application to begin running.
     * @param stage the primary stage for this application, onto which
     * the application scene can be set.
     * Applications may create other stages, if needed, but they will not be
     * primary stages.
     */
    @Override
    public void start(Stage stage) {
        gameLoop = new GameLoop();
        gameLoop.initializeGame(NUM_TILES);

        GridPane grid = new GridPane();

        // Create the grid of tiles
        for (Tile tile : gameLoop.board.getTiles()) {
            StackPane tilePane = new StackPane();
            tilePane.setPrefSize(TILE_SIZE, TILE_SIZE);
            List<TileLayer> layers = tile.getLayers();

            // Create shapes for each layer and add them to the tile pane
            for (TileLayer layer : layers) {
                javafx.scene.Node shape = createShape(layer);
                tilePane.getChildren().add(shape);
                grid.setHgap(10);
                grid.setVgap(10);
            }
            tilePane.setOnMouseClicked(e -> clickTile(tile, tilePane));
            grid.add(tilePane, tile.getTileNum() % 6, tile.getTileNum() / 6);
        }

        currentStreakLabel = new Text("Current Streak: 0");
        longestStreakLabel = new Text("Longest Streak: 0");
        HBox streakBox = new HBox(20, currentStreakLabel, longestStreakLabel);
        streakBox.setStyle("-fx-padding: 20;");

        VBox root = new VBox(grid, streakBox);

        stage.setScene(new Scene(root));
        stage.setTitle("Tiles Game");
        stage.show();

        updateStreakLabels();
    }

    /**
     * Handles the logic when a tile is clicked.
     * It manages selection, matching, and removal of tiles.
     * @param tile the Tile object that was clicked
     * @param tilePane the StackPane representing the clicked tile in the UI
     */
    private void clickTile(Tile tile, StackPane tilePane) {
        // Select the tile if none is selected
        if (selectedTile == null) {
            if (selectedTilePane != null) selectedTilePane.setStyle("-fx-border-color: none;");
            selectedTile = tile;
            selectedTilePane = tilePane;
            tilePane.setStyle("-fx-border-color: gold; -fx-border-width: 4;");
            return;
        }

        //  Deselect if the same tile is clicked
        if (selectedTile == tile) {
            tilePane.setStyle("-fx-border-color: none;");
            selectedTile = null;
            selectedTilePane = null;
            return;
        }

        // Check for a match
        int[] matchIndices = gameLoop.getMatchingLayer(selectedTile, tile);
        if (matchIndices != null) {
            gameLoop.removeLayer(selectedTile, matchIndices[0]);
            gameLoop.removeLayer(tile, matchIndices[1]);

            // Remove the top shapes from the UI
            if (selectedTilePane.getChildren().size() > matchIndices[0]) {
                selectedTilePane.getChildren().remove(matchIndices[0]);
            }
            if (tilePane.getChildren().size() > matchIndices[1]) {
                tilePane.getChildren().remove(matchIndices[1]);
            }

            // If a tile has no more layers, removes it from the grid
            if (selectedTile.getLayers().isEmpty()) {
                ((GridPane) selectedTilePane.getParent()).getChildren().remove(selectedTilePane);
            }
            if (tile.getLayers().isEmpty()) {
                ((GridPane) tilePane.getParent()).getChildren().remove(tilePane);
            }
        }

        // Reset selection
        selectedTilePane.setStyle("-fx-border-color: none;");
        selectedTile = null;
        selectedTilePane = null;
        updateStreakLabels();

        // Check for game over
        if (gameLoop.isGameOver()) {
            System.out.println("Game Over!");
        }
    }

    /**
     * Updates the labels displaying the current and longest streaks.
     */
    private void updateStreakLabels() {
        if (gameLoop.isGameOver()) {
            currentStreakLabel.setText("Game Over! ");
            return;
        }
        currentStreakLabel.setText("Current Streak: " + gameLoop.currentStreak);
        longestStreakLabel.setText("Longest Streak: " + gameLoop.longestStreak);
    }


    /**
     * Creates a JavaFX shape based on the TileLayer's shape and color.
     * @param layer the TileLayer object containing shape and color information
     * @return a JavaFX Node representing the shape
     */
    private javafx.scene.Node createShape(TileLayer layer) {
        Paint color = javafx.scene.paint.Color.valueOf(layer.getColor().name());
        switch (layer.getShape()) {
            case CIRCLE:
                return new Circle(30, color);
            case SQUARE:
                return new Rectangle(TILE_SIZE, TILE_SIZE, color);
            case TRIANGLE:
                Polygon triangle = new Polygon();
                triangle.getPoints().addAll(
                        0.0, (double) 80,
                        (double) 80 / 2, 0.0,
                        (double) 80, (double) 80
                );
                triangle.setFill(color);
                return triangle;
            case STAR:
                Polygon star = new Polygon();
                star.getPoints().addAll(
                        40.0, 0.0,
                        50.0, 30.0,
                        80.0, 30.0,
                        55.0, 50.0,
                        65.0, 80.0,
                        40.0, 60.0,
                        15.0, 80.0,
                        25.0, 50.0,
                        0.0, 30.0,
                        30.0, 30.0
                );
                star.setFill(color);
                return star;
            default:
                return null;
        }
    }
}
