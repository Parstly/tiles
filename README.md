# Tiles Game

@author Preston Quade. This is a game where you will match tiles on a board based on 
the color and shapes, each match will give you points and remove the layer that was matched.
The Game ends when you clear all of the tiles.

## Description of project
This is a simple tile matching game implemented in Java.

### Tile.java
This file contains the Tile class, which represents a single tile in the game.
Each tile will hold tile layers which consist of different shapes and colors. If you match two tiles
their layers will be removed.

### TileLayer.java
This file contains the TileLayer class, which represents a single layer of a tile. 
Each layer has a shape and a color.

### Board.java
This file contains the Board class, which represents the game board. The board is essentially a list
which holds all of the tiles in the game. It also contains methods for properly inistializing pairs of tiles
so that there will always be a match for every tile on the board.

### Display.java
This file contains the Display class, which is the GUI for the game. It is responsible for displaying the game
board and score.

