package TilesGame;
// @author Preston Quade
// TileLayer class represents a layer of a tile with specific shape and color.
public class TileLayer {
    // Enums for shape and color
    public enum Shape { CIRCLE, SQUARE, TRIANGLE, RECTANGLE }
    public enum Color { BLACK, WHITE, BLUE, RED, GREEN, YELLOW, ORANGE }

    private Shape shape;
    private Color color;

    // Constructor to initialize shape and color
    public TileLayer(Shape shape, Color color) {
        this.shape = shape;
        this.color = color;
    }

    // Getters and setters
    public Shape getShape() { return shape; }

    public Color getColor() { return color; }

    public void setShape(Shape shape) { this.shape = shape; }

    public void setColor(Color color) { this.color = color; }

}
