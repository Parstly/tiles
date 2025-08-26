// @author: Preston Quade

package TilesGame;

import java.util.ArrayList;
import java.util.List;

// Tile class represents a tile in the game with color, shape, and number attributes.
public class Tile {

    enum Color {
        BLACK, WHITE, BLUE, RED, GREEN, YELLOW, ORANGE
    }

    enum Shape {
        CIRCLE, SQUARE, TRIANGLE
    }

    private Color color;
    private Shape shape;
    private int tileNum;

    public Color getColor() {
        return color;
    }

    public Shape getShape() {
        return shape;
    }

    public int getTile() {
        return tileNum;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public void setShape(Shape shape) {
        this.shape = shape;
    }

    public void setTile(int tileNum) {
        this.tileNum = tileNum;
    }

    public void clearColor() {
        this.color = null;
    }

    public void clearShape() {
        this.shape = null;
    }

    public void clearTileNum() {
        this.tileNum = 0;
    }


    // If all features are clear then the came will be won
    public boolean isClear(Tile tile) {
        return color == null && shape == null && tile.getColor() == null;
    }

    public static void main(String[] args) {

    }
}
