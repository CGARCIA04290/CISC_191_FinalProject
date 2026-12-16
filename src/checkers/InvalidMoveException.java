package checkers;

//LO 5: Exception handling.
//A custom checked exception represents invalid
//movements and prohibited game actions.

/**
 * Custom checked exception used to indicate an invalid
 * movement or prohibited game action.
 */
public class InvalidMoveException extends Exception {
	 
	/**
	 * Constructs an exception with a message describing
	 * the reason for the invalid move.
	 *
	 * @param message the description of the invalid move
	 */
	public InvalidMoveException(String message) 
	 {
	        super(message);
	 }
}
