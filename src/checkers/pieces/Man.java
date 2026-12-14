
package checkers.pieces;

import checkers.PlayerColor;

public class Man extends Piece {

    public Man(PlayerColor color, int row, int col) {

        super(color, row, col);
    }

    @Override
    public boolean canMove(int newRow, int newCol) {

        int rowDifference = newRow - getRow();
        int colDifference = newCol - getCol();

        // Must move one square diagonally
        if (Math.abs(colDifference) != 1) {
            return false;
        }

        // Red moves upward
        if (getColor() == PlayerColor.RED) {
            return rowDifference == -1;
        }

        // Black moves downward
        return rowDifference == 1;
    }

    @Override
    public boolean isKing() {
        return false;
    }
}

