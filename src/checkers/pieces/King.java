package checkers.pieces;

import checkers.PlayerColor;

public class King extends Piece {

    public King(PlayerColor color, int row, int col) {

        super(color, row, col);
    }

    @Override
    public boolean canMove(int newRow, int newCol) {

        int rowDifference = Math.abs(newRow - getRow());
        int colDifference = Math.abs(newCol - getCol());

        // Kings can move one square diagonally
        return rowDifference == 1 && colDifference == 1;
    }

    @Override
    public boolean isKing() {
        return true;
    }
}
