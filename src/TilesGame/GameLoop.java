package TilesGame;
// @author Preston Quade

import javafx.application.Application;

// GameLoop class to manage the main game loop and interactions
// loops through with given parameter that will be the number of tiles, and will call the tile creation method.
// will have multiple layers of different shapes that are different colors, but the layers have to match atleast
// one other tile on the board in shape and color.
//public class GameLoop extends Application {
//    public static void main(String[] args) {
//        launch(args);
//    }
//
//}


// The game loop wil need to initialize the amount of tiles that is input and the input must be even.
// Then it will ask how many layers each tile will have, then loop through each tile creating one layer at a time.
// during this it will make sure that for layer one of each tile, there is at least one other tile that has the same
// shape and color, then move on to the next layer and repeat the process until all layers are filled.
// Once all tiles are created, it will shuffle the tiles and place them on the board in random positions.
// The game loop will then start the game, allowing the player to select tiles and check for matches.
// If a match is found, the tiles will be removed from the board and the player will score points.
// The game will continue until all tiles are matched or the player decides to quit.
// The game loop will also handle the end of the game, displaying the player's score and asking if they want to play again.
// If the player chooses to play again, the game loop will restart the process from the beginning.
public class GameLoop {
    public static void main(String[] args) {
        System.out.println("Welcome to the Tile Matching Game!");
        // Initialize game parameters
        int numberOfTiles = 8; // Example: must be even
        int layersPerTile = 2; // Example: number of layers per tile
        // Create and shuffle tiles
        // Place tiles on the board
        // Start game loop
        // Handle player interactions
        // End game and display score
        System.out.println("Game Over! Thanks for playing.");
    }
}