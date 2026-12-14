package checkers;

import checkers.pieces.Piece;

public class GameModel {

    private GameBoard board;
    private Player redPlayer;
    private Player blackPlayer;
    private PlayerColor currentTurn;

    public GameModel() {

        board = new GameBoard();

        redPlayer = new Player(PlayerColor.RED);
        blackPlayer = new Player(PlayerColor.BLACK);

        currentTurn = PlayerColor.RED;
    }

    public Player getRedPlayer() {
        return redPlayer;
    }

    public Player getBlackPlayer() {
        return blackPlayer;
    }
    
    public GameBoard getBoard() {
        return board;
    }

    public PlayerColor getCurrentTurn() {
        return currentTurn;
    }

    public Piece getPieceAt(int row, int col) {
        return board.getPiece(row, col);
    }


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



public boolean isGameOver() {

    // Check whether either player has lost all pieces
    return redPlayer.getPieceCount() == 0 ||
           blackPlayer.getPieceCount() == 0;
}

public String getWinner() {

    if (redPlayer.getPieceCount() == 0) {
        return "Black wins!";
    }

    if (blackPlayer.getPieceCount() == 0) {
        return "Red wins!";
    }

    return "Game is still in progress.";
}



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

