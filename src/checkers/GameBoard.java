
package checkers;

import java.util.ArrayList;
import checkers.pieces.King;
import checkers.pieces.Piece;
import checkers.pieces.Man;

/**
 * Represents the eight-by-eight Checkers board.
 * Stores and manages active pieces, validates movements,
 * performs captures, and promotes regular pieces to kings.
 */
public class GameBoard {

    private static final int SIZE = 8;

    // LO 2: Arrays.
    // A two-dimensional array stores pieces according to
    // their row and column positions on the game board.
    private Piece[][] board;

    // LO 8: Generic collections.
    // A generic ArrayList dynamically stores all active
    // Piece objects, including Man and King objects.
    private ArrayList<Piece> pieces;

    
    /**
     * Constructs a new game board and initializes the
     * collection of active pieces and their starting positions.
     */
    public GameBoard() {

        board = new Piece[SIZE][SIZE];

        pieces = new ArrayList<>();

        initializeBoard();
    }

    // Set up the starting positions
    /**
     * Places twelve red and twelve black regular pieces
     * in their initial positions on the board.
     */
    private void initializeBoard() {

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                // Black pieces occupy the top three rows
                if (row < 3 && (row + col) % 2 == 1) {

                    Piece piece = new Man(
                        PlayerColor.BLACK, row, col
                    );

                    board[row][col] = piece;
                    // LO 8: Generic collections.
                    // Adds a newly initialized piece to the collection
                    // of active game pieces.
                    pieces.add(piece);
                }

                // Red pieces occupy the bottom three rows
                else if (row > 4 && (row + col) % 2 == 1) {

                    Piece piece = new Man(
                        PlayerColor.RED, row, col
                    );

                    board[row][col] = piece;
                    pieces.add(piece);
                }
            }
        }
    }

    // Retrieve a piece
    /**
     * Retrieves the piece at the specified board position.
     *
     * @param row the row index
     * @param col the column index
     * @return the piece at the specified position, or null
     *         if the square is empty
     */
    public Piece getPiece(int row, int col) {

        return board[row][col];
    }

    // Retrieve all active pieces
    /**
     * Returns the collection of all active pieces on the board.
     *
     * @return the ArrayList containing all active pieces
     */
    public ArrayList<Piece> getPieces() {

        return pieces;
    }

    // Get total number of pieces
    /**
     * Returns the total number of active pieces on the board.
     *
     * @return the number of remaining pieces
     */
    public int getPieceCount() {

        return pieces.size();
    }


    /**
     * Validates and performs a movement between two board positions.
     * Removes captured pieces and promotes regular pieces to kings
     * when they reach the opposite end of the board.
     *
     * @param fromRow the starting row
     * @param fromCol the starting column
     * @param toRow the destination row
     * @param toCol the destination column
     * @throws InvalidMoveException if the requested movement
     *         violates the implemented movement rules
     */
public void movePiece(int fromRow, int fromCol,
                      int toRow, int toCol)
                      throws InvalidMoveException {

    // Check that both positions are inside the board
    if (fromRow < 0 || fromRow >= SIZE ||
        fromCol < 0 || fromCol >= SIZE ||
        toRow < 0 || toRow >= SIZE ||
        toCol < 0 || toCol >= SIZE) {

        throw new InvalidMoveException("Position is outside the board.");
    }

    // Find the moving piece
    Piece piece = board[fromRow][fromCol];

    if (piece == null) {
        throw new InvalidMoveException("There is no piece in that square.");
    }

    // Check destination
    if (board[toRow][toCol] != null) {
    	// LO 5: Exception handling.
    	// Throws a custom exception when a movement
    	// violates the rules of the game.
        throw new InvalidMoveException("That square is occupied.");
    }

    int rowDifference = toRow - fromRow;
    int colDifference = toCol - fromCol;

    // Check for a normal move
    if (Math.abs(rowDifference) == 1 &&
        Math.abs(colDifference) == 1) {

        if (!piece.canMove(toRow, toCol)) {
            throw new InvalidMoveException("That piece cannot move there.");
        }

    }

    // Check for a capturing move
    else if (Math.abs(rowDifference) == 2 &&
             Math.abs(colDifference) == 2) {

        int middleRow = (fromRow + toRow) / 2;
        int middleCol = (fromCol + toCol) / 2;

        Piece capturedPiece = board[middleRow][middleCol];

        // There must be an opponent's piece in the middle
        if (capturedPiece == null) {
            throw new InvalidMoveException("There is no piece to capture.");
        }

        if (capturedPiece.getColor() == piece.getColor()) {
            throw new InvalidMoveException("You cannot capture your own piece.");
        }

        // Regular pieces can only capture forward
        if (!piece.isKing()) {
            if (piece.getColor() == PlayerColor.RED && rowDifference != -2) {
                throw new InvalidMoveException("Red pieces must capture forward.");
            }

            if (piece.getColor() == PlayerColor.BLACK && rowDifference != 2) {
                throw new InvalidMoveException("Black pieces must capture forward.");
            }
        }

        // Remove captured piece from board and collection
        board[middleRow][middleCol] = null;
        pieces.remove(capturedPiece);

    }

    else {
        throw new InvalidMoveException("Invalid movement distance.");
    }

    // Move the piece
    board[toRow][toCol] = piece;
    board[fromRow][fromCol] = null;

    piece.setPosition(toRow, toCol);

    // Promote to king
    if (piece instanceof Man) {

        if ((piece.getColor() == PlayerColor.RED && toRow == 0) ||
            (piece.getColor() == PlayerColor.BLACK && toRow == 7)) {

            Piece king = new King(piece.getColor(), toRow, toCol);

            board[toRow][toCol] = king;
            pieces.set(pieces.indexOf(piece), king);
        }
    }
}

}

