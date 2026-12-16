
package checkers.pieces;

import checkers.PlayerColor;

//LO 4: Inheritance and polymorphism.
//Man inherits shared properties and methods from Piece
//and overrides methods to define regular piece behavior.

/**
 * Represents a regular, non-king Checkers piece.
 * Regular pieces can move one square diagonally
 * forward according to their color.
 */
public class Man extends Piece {

	/**
	 * Constructs a regular piece with the specified
	 * color and starting position.
	 *
	 * @param color the color of the piece
	 * @param row the initial row index
	 * @param col the initial column index
	 */
	public Man(PlayerColor color, int row, int col) {

        super(color, row, col);
    }

	/**
	 * Determines whether the regular piece can move one
	 * square diagonally forward.
	 *
	 * @param newRow the destination row
	 * @param newCol the destination column
	 * @return true if the movement is permitted by the
	 *         regular piece's movement rules; otherwise, false
	 */
    @Override
    public boolean canMove(int newRow, int newCol) {

        int rowDifference = newRow - getRow();
        int colDifference = newCol - getCol();

        // Must move one square diagonally
        if (Math.abs(colDifference) != 1) {
            return false;
        }

        // Red moves upward
        if (getColor() == PlayerColor.RED) {
            return rowDifference == -1;
        }

        // Black moves downward
        return rowDifference == 1;
    }

    /**
     * Indicates that this piece is not a king.
     *
     * @return false because this is a regular piece
     */
    @Override
    public boolean isKing() {
        return false;
    }
}

