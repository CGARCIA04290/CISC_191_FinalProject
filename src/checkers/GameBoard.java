
package checkers;

import java.util.ArrayList;

import checkers.pieces.Piece;
import checkers.pieces.Man;

public class GameBoard {

    private static final int SIZE = 8;

    // Store pieces on the board
    private Piece[][] board;

    // Track all active pieces
    private ArrayList<Piece> pieces;

    public GameBoard() {

        board = new Piece[SIZE][SIZE];

        pieces = new ArrayList<>();

        initializeBoard();
    }

    // Set up the starting positions
    private void initializeBoard() {

        for (int row = 0; row < SIZE; row++) {

            for (int col = 0; col < SIZE; col++) {

                // Black pieces occupy the top three rows
                if (row < 3 && (row + col) % 2 == 1) {

                    Piece piece = new Man(
                        PlayerColor.BLACK, row, col
                    );

                    board[row][col] = piece;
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
    public Piece getPiece(int row, int col) {

        return board[row][col];
    }

    // Retrieve all active pieces
    public ArrayList<Piece> getPieces() {

        return pieces;
    }

    // Get total number of pieces
    public int getPieceCount() {

        return pieces.size();
    }


public void movePiece(int fromRow, int fromCol,
                      int toRow, int toCol)
                      throws InvalidMoveException {

    // Check that the positions are inside the board
    if (fromRow < 0 || fromRow >= SIZE ||
        fromCol < 0 || fromCol >= SIZE ||
        toRow < 0 || toRow >= SIZE ||
        toCol < 0 || toCol >= SIZE) {

        throw new InvalidMoveException("Position is outside the board.");
    }

    // Find the piece being moved
    Piece piece = board[fromRow][fromCol];

    if (piece == null) {
        throw new InvalidMoveException("There is no piece in that square.");
    }

    // Make sure the destination is empty
    if (board[toRow][toCol] != null) {
        throw new InvalidMoveException("That square is occupied.");
    }

    // Check whether the piece can move there
    if (!piece.canMove(toRow, toCol)) {
        throw new InvalidMoveException("That piece cannot move there.");
    }

    // Update the board
    board[toRow][toCol] = piece;
    board[fromRow][fromCol] = null;

    // Update the piece's internal position
    piece.setPosition(toRow, toCol);
}

    
}

