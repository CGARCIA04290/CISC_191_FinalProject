package checkers;

import checkers.pieces.Piece;

/**
 * Represents the model of the Checkers game.
 * Manages the game board, players, turns, piece counts,
 * and win conditions.
 */
public class GameModel {

	// LO 3: Objects and classes.
	// GameModel maintains has-a relationships with a
	// GameBoard object and two Player objects.
    private GameBoard board;
    private Player redPlayer;
    private Player blackPlayer;
    private PlayerColor currentTurn;

    /**
     * Initializes a new game board and two players,
     * with the red player taking the first turn.
     */
    public GameModel() {

        board = new GameBoard();

        redPlayer = new Player(PlayerColor.RED);
        blackPlayer = new Player(PlayerColor.BLACK);

        currentTurn = PlayerColor.RED;
    }

    /**
     * Returns the red player.
     *
     * @return the red player object
     */
    public Player getRedPlayer() {
        return redPlayer;
    }

    /**
     * Returns the black player.
     *
     * @return the black player object
     */
    public Player getBlackPlayer() {
        return blackPlayer;
    }
    
    /**
     * Returns the current game board.
     *
     * @return the game board object
     */
    public GameBoard getBoard() {
        return board;
    }

    /**
     * Returns the color of the player whose turn it is.
     *
     * @return the current player's color
     */
    public PlayerColor getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Retrieves the piece at the specified board position.
     *
     * @param row the row index
     * @param col the column index
     * @return the piece at the specified position, or null
     *         if the square is empty
     */
    public Piece getPieceAt(int row, int col) {
        return board.getPiece(row, col);
    }

    /**
     * Attempts to move a piece on behalf of the current player.
     * Updates the opponent's piece count if a capture occurs
     * and switches turns after a successful move.
     *
     * @param fromRow the starting row
     * @param fromCol the starting column
     * @param toRow the destination row
     * @param toCol the destination column
     * @throws InvalidMoveException if the attempted move is invalid
     *         or the game has already ended
     */
public void movePiece(int fromRow, int fromCol,
                      int toRow, int toCol)
                      throws InvalidMoveException {
	if (isGameOver()) {
	    throw new InvalidMoveException("The game is already over!");
	}
    Piece piece = board.getPiece(fromRow, fromCol);

    if (piece == null) {
        throw new InvalidMoveException("No piece selected.");
    }

    if (piece.getColor() != currentTurn) {
        throw new InvalidMoveException("It is not your turn.");
    }

    // Check whether this move captures an opponent
    boolean isCapture = Math.abs(toRow - fromRow) == 2;

    PlayerColor opponentColor =
        currentTurn == PlayerColor.RED
        ? PlayerColor.BLACK
        : PlayerColor.RED;

    // Perform the move
    board.movePiece(fromRow, fromCol, toRow, toCol);

    // Update captured player's piece count
    if (isCapture) {

        if (opponentColor == PlayerColor.RED) {
            redPlayer.removePiece();
        } else {
            blackPlayer.removePiece();
        }
    }

    // Switch turns
    if (currentTurn == PlayerColor.RED) {
        currentTurn = PlayerColor.BLACK;
    } else {
        currentTurn = PlayerColor.RED;
    }
}



/**
 * Determines whether either player has lost all their pieces.
 *
 * @return true if the game has ended; otherwise, false
 */
public boolean isGameOver() {

    // Check whether either player has lost all pieces
    return redPlayer.getPieceCount() == 0 ||
           blackPlayer.getPieceCount() == 0;
}

/**
 * Determines the winner based on the remaining piece counts.
 *
 * @return a message identifying the winner or indicating
 *         that the game is still in progress
 */
public String getWinner() {

    if (redPlayer.getPieceCount() == 0) {
        return "Black wins!";
    }

    if (blackPlayer.getPieceCount() == 0) {
        return "Red wins!";
    }

    return "Game is still in progress.";
}



/**
 * Resets the game board, player piece counts, and current
 * turn to their initial states.
 */
public void resetGame() {

    // Create a fresh board with 24 pieces
    board = new GameBoard();

    // Reset both players
    redPlayer = new Player(PlayerColor.RED);
    blackPlayer = new Player(PlayerColor.BLACK);

    // Red starts again
    currentTurn = PlayerColor.RED;
}

}

