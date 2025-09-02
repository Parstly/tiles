# Tiles Game

This is a version of the NY times tiles puzzle game. 

## How to play
To play a board of tiles will be generated, and you must 
click two different tiles to compare. Each match will give you points and remove the layer that was matched.
The Game ends when you clear all the tiles.

## Description of project
The main method to run the game is in the Display.java file.
The display class is responsible for creating the GUI and handling user interactions through clickable tiles.
Most of the game methods are called from the GameLoop.java class. Board.java is responsible for creating the board and 
handling the tiles. Tile.java is responsible for creating the tiles and their properties. TileLayer.java is used to
create the layers for each tile.

### Potential improvements
- Add a timer to the game
- Add more variety to layers, ie. different locations for shapes.


