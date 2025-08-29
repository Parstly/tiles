package TilesGame;
// @author Preston Quade
// Board class to manage the collection of tiles and properly generates pairs of tiles that match, holding the tiles
// in a list and shuffling them to randomize their positions.

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Board {
    private List<Tile> tiles;
    final int NUMLAYERS = 5;

    public Board(int numTiles) {
        if (numTiles <= 0 || numTiles % 2 != 0 || numTiles < 30 || numTiles > 50) {
        System.out.println("Invalid number of tiles. Must be even and between 30-50!");
            System.exit(0);
        }

        tiles = new ArrayList<>();
        for (int i = 0; i < numTiles; i++) {
            tiles.add(new Tile(new ArrayList<>(), i));
        }

        Random random = new Random();
        for (int layer = 0; layer < NUMLAYERS; layer++) {
            List<TileLayer> pairs = new ArrayList<>();

            // Generates a layer for two different tiles picking randomly from the enums.
            for  (int i = 0; i < numTiles / 2; i++) {
                TileLayer.Shape shape = TileLayer.Shape.values()[random.nextInt(TileLayer.Shape.values().length)];
                TileLayer.Color color = TileLayer.Color.values()[random.nextInt(TileLayer.Color.values().length)];
                pairs.add(new TileLayer(shape, color));
            }

            // List with all the tile positions.
            List<Integer> tileIndices = new ArrayList<>();
            for (int i = 0; i < numTiles; i++) {
                tileIndices.add(i);
            }
                Collections.shuffle(pairs, random);
                int index = 0;

                // Adds the pair to two different tiles to ensure match.
                for (TileLayer pair : pairs) {
                    tiles.get(tileIndices.get(index++)).getLayers().add(pair);
                    tiles.get(tileIndices.get(index++)).getLayers().add(pair);
                }
        }
        Collections.shuffle(tiles, random);
    }

    public List<Tile> getTiles() { return tiles; }

    public void removeTile(Tile tile) { tiles.remove(tile); }

}





