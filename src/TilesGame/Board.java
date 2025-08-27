package TilesGame;

import java.util.Map;

public class Board {
    Map<Integer, Tile> boardTiles;

    // Make a board class that holds the tiles in a map with the key being the position on the board (0-8)
    // and the value being the tile object

    public Board(Map<Integer, Tile> boardTiles) {
        this.boardTiles = boardTiles;
    }



    // The board class should have a method to get the tile at a specific position
    public Tile getTileAtPosition(int position) {
        return boardTiles.get(position);
    }

    public Map<Integer, Tile> getBoardTiles() {
        return boardTiles;
    }

    public void setBoardTiles(Map<Integer, Tile> boardTiles) {
        this.boardTiles = boardTiles;
    }


}
