/**
 *
 * @author Preston Quade
 * TileLayer class represents a layer of a tile with specific shape and color.
 * Each layer has a shape and a color, and the class provides methods to get and set these properties.
 * It also includes a static method to get the allowed colors for a given shape.
 *
 */


package TilesGame;

import java.util.EnumSet;
import java.util.Set;


public class TileLayer {
    // Enums for shape and color
    public enum Shape { SQUARE, TRIANGLE, CIRCLE, STAR }
    public enum Color { BLUE, RED, GREEN, YELLOW, ORANGE, PURPLE, PINK,
        GREY, CYAN, CORAL, MAROON, NAVY, PERU, BLACK, BISQUE, GOLD, LIME, TEAL, VIOLET }

    private Shape shape;
    private Color color;

    /**
     * Constructor to initialize the tile layer with a shape and color.
      * @param shape shape of the layer
     * @param color color of the layer
     */
    public TileLayer(Shape shape, Color color) {
        this.shape = shape;
        this.color = color;
    }

    /**
     * Getter for the shape of the tile layer.
      * @return shape
     */
    public Shape getShape() { return shape; }

    /**
     * Getter for the color of the tile layer.
     * @return color
     */
    public Color getColor() { return color; }


    /**
     * Static method to get the allowed colors for a given shape so that the shapes are distinguishable
     * when on top of each other.
     * @param shape the shape for which to get the allowed colors
     * @return a set of allowed colors for the specified shape
     */
    public static Set<Color> getShapeColors(Shape shape) {
        switch (shape) {
            case SQUARE:
                return EnumSet.of(Color.BLUE, Color.RED, Color.GREEN, Color.CORAL, Color.BLACK);
            case TRIANGLE:
                return EnumSet.of(Color.YELLOW, Color.ORANGE, Color.PURPLE, Color.MAROON);
            case CIRCLE:
                return EnumSet.of(Color.PINK, Color.CYAN, Color.GREY, Color.NAVY, Color.PERU);
            case STAR:
                return EnumSet.of(Color.BISQUE, Color.GOLD, Color.LIME, Color.TEAL, Color.VIOLET);
            default:
                return EnumSet.noneOf(Color.class);
        }
    }
}
