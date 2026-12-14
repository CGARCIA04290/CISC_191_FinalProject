package checkers;

public class Player {

    private PlayerColor color;
    private int pieceCount;

    public Player(PlayerColor color) {
        this.color = color;
        this.pieceCount = 12;
    }

    public PlayerColor getColor() {
        return color;
    }

    public int getPieceCount() {
        return pieceCount;
    }

    public void removePiece() {
        if (pieceCount > 0) {
            pieceCount--;
        }
    }
}
