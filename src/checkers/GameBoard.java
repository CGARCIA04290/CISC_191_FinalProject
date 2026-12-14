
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

}

