/**
 *
 * @author Preston Quade
 * Tile class represents a tile in the game with color, shape, and number identifier.
 * Each tile can have multiple layers.
 *
 */


package TilesGame;

import java.util.ArrayList;
import java.util.List;


public class Tile {
    private List<TileLayer> layers;
    private int tileNum;

    /**
     * Constructor to initialize the tile with layers and a tile number.
     * @param layers a list of TileLayer objects representing the layers of the tile
     * @param tileNum an integer representing the tile's unique identifier
     */
    public Tile(List<TileLayer> layers, int tileNum) {
        this.layers = new ArrayList<>(layers);
        this.tileNum = tileNum;
    }

    /**
     * Getter for the layers of the tile.
     * @return a list of TileLayer objects representing the layers of the tile
     */
    public List<TileLayer> getLayers() {
        return layers;
    }

    /**
     * Getter for the tile number.
     * @return an integer representing the tile's unique identifier
     */
    public int getTileNum() {
        return tileNum;
    }



    // Method for testing purposes
    public static void main(String[] args) {
        // Example usage
        List<TileLayer> layers = new ArrayList<>();
        layers.add(new TileLayer(TileLayer.Shape.CIRCLE, TileLayer.Color.RED));
        layers.add(new TileLayer(TileLayer.Shape.SQUARE, TileLayer.Color.BLUE));

        Tile tile = new Tile(layers, 1);
        System.out.println("Tile Number: " + tile.getTileNum());
        for (TileLayer layer : tile.getLayers()) {
            System.out.println("Layer Shape: " + layer.getShape() + ", Color: " + layer.getColor());
        }
    }

}
