package TilesGame;

import java.util.ArrayList;
import java.util.List;

enum Color {
    BLACK, WHITE, BLUE, RED, GREEN, YELLOW, ORANGE
}

enum Shape {
    CIRCLE, SQUARE, TRIANGLE
}

public class Tile {

    private Color color;
    private Shape shape;
    private int tileNum;
    private List<Object> features;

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

    // I want this to list all the features, Color, Shape, etc., so that they can be removed and cleared from the tile.
    public void setFeatures() {
        this.features = new ArrayList<Object>();
        features.add(color);
        features.add(shape);
        features.add(tileNum);
    }

    // If all tiles are clear then the came will be won
    public boolean isClear(Tile tile) {
        return features.isEmpty();
    }

    public static void main(String[] args) {

    }
}
