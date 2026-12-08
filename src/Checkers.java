
public class Checkers {

	    // Create an 8x8 board
	    private static char[][] board = new char[8][8];

	    // Keep track of whose turn it is
	    private static char currentPlayer = 'R';

	    public static void main(String[] args) {

	        initializeBoard();

	        printBoard();

	    }

	    // Set up the board
	    public static void initializeBoard() {

	        for (int row = 0; row < 8; row++) {

	            for (int col = 0; col < 8; col++) {
// This checks whether we're in the top three rows and on a playable square.
// The % 2 checks whether the row and column combination produces an odd number.
	                // Black pieces occupy the top 3 rows
	                if (row < 3 && (row + col) % 2 == 1) {
	                    board[row][col] = 'B';
	                }

	                // Red pieces occupy the bottom 3 rows
	                else if (row > 4 && (row + col) % 2 == 1) {
	                    board[row][col] = 'R';
	                }

	                // Empty squares
	                else {
	                    board[row][col] = '.';
	                }
	            }
	        }
	    }

	    // Display the board
	    public static void printBoard() {

	        System.out.println("  0 1 2 3 4 5 6 7");

	        for (int row = 0; row < 8; row++) {

	            System.out.print(row + " ");

	            for (int col = 0; col < 8; col++) {

	                System.out.print(board[row][col] + " ");

	            }

	            System.out.println();
	        }
	    }
	    
	    public enum PlayerColor {
	    	RED , BLACK 
	    }
	}

