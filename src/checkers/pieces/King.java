package checkers.pieces;

import checkers.PlayerColor;

/**
 * Represents a king Checkers piece.
 * Kings can move one square diagonally in either direction.
 */
public class King extends Piece {

	/**
	 * Constructs a king with the specified color and position.
	 *
	 * @param color the color of the king
	 * @param row the initial row index
	 * @param col the initial column index
	 */
	public King(PlayerColor color, int row, int col) {

        super(color, row, col);
    }

	/**
	 * Determines whether the king can move one square
	 * diagonally in any direction.
	 *
	 * @param newRow the destination row
	 * @param newCol the destination column
	 * @return true if the movement is permitted by the
	 *         king's movement rules; otherwise, false
	 */
    @Override
    public boolean canMove(int newRow, int newCol) {

        int rowDifference = Math.abs(newRow - getRow());
        int colDifference = Math.abs(newCol - getCol());

        // Kings can move one square diagonally
        return rowDifference == 1 && colDifference == 1;
    }

    /**
     * Indicates that this piece is a king.
     *
     * @return true because this piece is a king
     */
    @Override
    public boolean isKing() {
        return true;
    }
}
