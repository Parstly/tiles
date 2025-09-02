/**
 *
 * @author Preston Quade
 * Board class represents the game board containing a list of tiles.
 *
 */


package TilesGame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;


public class Board {
    private List<Tile> tiles;
    final int NUMLAYERS = 4;

    /**
     * Constructor to initialize the board with a specified number of tiles.
     * Each tile is assigned layers with shapes and colors in pairs.
     * @param numTiles the number of tiles to initialize the board with (must be even)
     */
    public Board(int numTiles) {
        tiles = new ArrayList<>();
        for (int i = 0; i < numTiles; i++) {
            tiles.add(new Tile(new ArrayList<>(), i));
        }

        Random random = new Random();
        for (int layer = 0; layer < NUMLAYERS; layer++) {
            List<TileLayer> pairs = new ArrayList<>();

            // Create pairs of shapes and colors
            for  (int i = 0; i < numTiles / 2; i++) {
                TileLayer.Shape shape;
                if (layer == 0) {
                    shape = TileLayer.Shape.SQUARE;
                } else if (layer == 1) {
                    shape = TileLayer.Shape.TRIANGLE;
                } else if (layer == 2) {
                    shape = TileLayer.Shape.CIRCLE;
                } else {
                    shape = TileLayer.Shape.STAR;
                }
                List <TileLayer.Color> allowedColors = new ArrayList<>(TileLayer.getShapeColors(shape));
                TileLayer.Color color = allowedColors.get(random.nextInt(allowedColors.size()));
                if (random.nextDouble() > 0.3) {
                    // 80% chance to add layer for more randomness
                    pairs.add(new TileLayer(shape, color));
                }
            }

            // Shuffle and assign pairs to tiles
            List<Integer> randomizer = new ArrayList<>();
            for (int i = 0; i < numTiles; i++) randomizer.add(i);
            Collections.shuffle(randomizer);
            int index = 0;
            for (TileLayer pair : pairs) {
                tiles.get(randomizer.get(index++)).getLayers().add(pair);
                tiles.get(randomizer.get(index++)).getLayers().add(pair);
            }
        }
        Collections.shuffle(tiles);
    }

    /**
     * Getter for the list of tiles on the board.
     * @return a list of Tile objects representing the tiles on the board
     */
    public List<Tile> getTiles() { return tiles; }

    /**
     * Removes a tile from the board.
     * @param tile the Tile object to be removed from the board
     */
    public void removeTile(Tile tile) { tiles.remove(tile); }

}





