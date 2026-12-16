package checkers.pieces;

/**
 * Defines the movement contract for Checkers pieces.
 * Implementing classes must specify their movement behavior.
 */
public interface Movable {

	/**
	 * Determines whether the piece can perform a regular
	 * movement to the specified position based on its
	 * individual movement rules.
	 *
	 * @param newRow the destination row
	 * @param newCol the destination column
	 * @return true if the movement satisfies the piece's
	 *         movement rules; otherwise, false
	 */
	boolean canMove(int newRow, int newCol);;

}

