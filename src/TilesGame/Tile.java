// @author: Preston Quade

package TilesGame;

import java.util.ArrayList;
import java.util.List;

// Tile class represents a tile in the game with color, shape, and number attributes.
public class Tile {
    private List<TileLayer> layers;
    private int tileNum;

    public Tile(List<TileLayer> layers, int tileNum) {
        this.layers = new ArrayList<>(layers);
        this.tileNum = tileNum;
    }

    public List<TileLayer> getLayers() {
        return layers;
    }

    public void setTileNum(int tileNum) {
        this.tileNum = tileNum;
    }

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
