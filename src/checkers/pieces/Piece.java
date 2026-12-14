
package checkers.pieces;

import checkers.PlayerColor;

public abstract class Piece implements Movable {

    // Piece properties
    private PlayerColor color;
    private int row;
    private int col;

    // Constructor
    public Piece(PlayerColor color, int row, int col) {

        this.color = color;
        this.row = row;
        this.col = col;
    }

    // Getters
    public PlayerColor getColor() {
        return color;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    // Update piece position
    public void setPosition(int row, int col) {

        this.row = row;
        this.col = col;
    }

    // Identify whether piece is a king
    public abstract boolean isKing();

}

