package TilesGame;

public class TileLayer {
    public enum Shape { CIRCLE, SQUARE, TRIANGLE }
    public enum Color { BLACK, WHITE, BLUE, RED, GREEN, YELLOW, ORANGE }

    private Shape shape;
    private Color color;

    public TileLayer(Shape shape, Color color) {
        this.shape = shape;
        this.color = color;
    }

    public Shape getShape() { return shape; }

    public Color getColor() { return color; }

    public void setShape(Shape shape) { this.shape = shape; }

    public void setColor(Color color) { this.color = color; }

}
