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

        Piece piece = board.getPiece(fromRow, fromCol);

        if (piece == null) {
            throw new InvalidMoveException("No piece selected.");
        }

        if (piece.getColor() != currentTurn) {
            throw new InvalidMoveException("It is not your turn.");
        }

        board.movePiece(fromRow, fromCol, toRow, toCol);

        // Switch turns after a successful move
        if (currentTurn == PlayerColor.RED) {
            currentTurn = PlayerColor.BLACK;
        } else {
            currentTurn = PlayerColor.RED;
        }
    }
}

