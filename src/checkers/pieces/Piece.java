
package checkers.pieces;

import checkers.PlayerColor;

//LO 1: Object-oriented programming.
//Piece objects store data such as the 
//player color, row, and column.

/**
 * Abstract superclass representing a Checkers piece.
 * Defines the shared properties and behaviors of
 * regular pieces and kings.
 */
public abstract class Piece implements Movable {

    // Piece properties
    private PlayerColor color;
    private int row;
    private int col;

    // Constructor
    /**
     * Initializes a piece with a specified color and position.
     *
     * @param color the color of the piece
     * @param row the initial row index
     * @param col the initial column index
     */
    public Piece(PlayerColor color, int row, int col) {

        this.color = color;
        this.row = row;
        this.col = col;
    }

    // Getters
    /**
     * Returns the color of the piece.
     *
     * @return the piece's color
     */
    public PlayerColor getColor() {
        return color;
    }

    /**
     * Returns the current row of the piece.
     *
     * @return the current row index
     */
    public int getRow() {
        return row;
    }

    /**
     * Returns the current column of the piece.
     *
     * @return the current column index
     */
    public int getCol() {
        return col;
    }

    // Update piece position
    /**
     * Updates the stored position of the piece.
     *
     * @param row the new row index
     * @param col the new column index
     */
    public void setPosition(int row, int col) {

        this.row = row;
        this.col = col;
    }

    // Identify whether piece is a king
    /**
     * Determines whether the piece is a king.
     *
     * @return true if the piece is a king; otherwise, false
     */
    public abstract boolean isKing();;

}

