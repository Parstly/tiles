/**
 *
 * @author Preston Quade
 * GameLoop class to manage the game state, including score, board, and game logic.
 *
 */


package TilesGame;

import java.util.List;


public class GameLoop {
    public int currentStreak;
    public int longestStreak;
    public Board board;

    /**
     * Initializes the game with a specified number of tiles.
     * @param numTiles the number of tiles to initialize the game with (must be even and between 30-50)
     */
    public void initializeGame(int numTiles) {
        if (numTiles % 2 != 0 || numTiles < 30 || numTiles > 50) {
            System.out.println("Invalid number of tiles. Must be even and between 30-50!");
            System.exit(0);
        }
        this.board = new Board(numTiles);
        this.currentStreak = 0;
        this.longestStreak = 0;
    }

    /**
     * Removes a layer from a tile at the specified index.
     * If the tile has no more layers after removal, it is removed from the board.
     * @param tile the tile from which to remove the layer
     * @param index the index of the layer to remove
     */
    public void removeLayer(Tile tile, int index) {
        List<TileLayer> layers = tile.getLayers();
        if (index >= 0 && index < layers.size()) {
            layers.remove(index);
            if (layers.isEmpty()) {
                board.removeTile(tile);
            }
        }
    }

    /**
     * Checks if two tiles have a matching layer (same shape and color).
     * @param tile1 the first tile to compare
     * @param tile2 the second tile to compare
     * @return true if there is a matching layer, false otherwise
     */
    public boolean isMatch(Tile tile1, Tile tile2) {
        List<TileLayer> layers1 = tile1.getLayers();
        List<TileLayer> layers2 = tile2.getLayers();
        for (TileLayer layer1 : layers1) {
            for (TileLayer layer2 : layers2) {
                if (layer1.getShape() == layer2.getShape() && layer1.getColor() == layer2.getColor()) {
                    return true;
                }
            }
        }
        currentStreak = 0;
        return false;
    }

    /**
     * Finds the indices of the matching layers in two tiles.
     * Returns an array with the indices of the matching layers in tile1 and tile2, or null if no match is found.
     * @param tile1 the first tile to compare
     * @param tile2 the second tile to compare
     * @return an array of two integers representing the indices of the matching layers, or null if no match is found
     */
    public int[] getMatchingLayerIndices(Tile tile1, Tile tile2) {
        List<TileLayer> layers1 = tile1.getLayers();
        List<TileLayer> layers2 = tile2.getLayers();
        for (int i = 0; i < layers1.size(); i++) {
            for (int j = 0; j < layers2.size(); j++) {
                if (layers1.get(i).getShape() == layers2.get(j).getShape() &&
                        layers1.get(i).getColor() == layers2.get(j).getColor()) {
                    currentStreak += 1;
                    if (currentStreak > longestStreak) {
                        longestStreak = currentStreak;
                    }
                    return new int[]{i, j};
                }
            }
        }
        currentStreak = 0;
        return null;
    }

    /**
     * Checks if the game is over (i.e., all tiles have been removed).
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return board.getTiles().isEmpty();
    }
}

