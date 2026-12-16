package checkers;

/**
 * Represents a player in the Checkers game.
 * Stores the player's color and remaining piece count.
 */
public class Player {

    private PlayerColor color;
    private int pieceCount;

    /**
     * Initializes a player with a specified color
     * and twelve starting pieces.
     *
     * @param color the player's color
     */
    public Player(PlayerColor color) {
        this.color = color;
        this.pieceCount = 12;
    }

    /**
     * Returns the player's color.
     *
     * @return the color assigned to the player
     */
    public PlayerColor getColor() {
        return color;
    }

    /**
     * Returns the player's remaining piece count.
     *
     * @return the number of remaining pieces
     */
    public int getPieceCount() {
        return pieceCount;
    }

    /**
     * Decrements the player's remaining piece count by one
     * when the count is greater than zero.
     */
    public void removePiece() {
        if (pieceCount > 0) {
            pieceCount--;
        }
    }
}
