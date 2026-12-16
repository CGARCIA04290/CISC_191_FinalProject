
package checkers.controller;

import checkers.view.GameView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import checkers.GameModel;
import checkers.PlayerColor;
import checkers.pieces.Piece;
import checkers.pieces.King;
import checkers.InvalidMoveException;

/**
 * Represents the controller of the Checkers game.
 * Handles user interactions, communicates with the model,
 * and updates the graphical user interface.
 */
public class GameController {

    private GameView view;
    private GameModel model;
    
    // Remember the selected square
    private int selectedRow = -1;
    private int selectedCol = -1;

    /**
     * Initializes the game model, connects it to the view,
     * and registers event listeners for user interactions.
     *
     * @param view the graphical user interface of the game
     */
    public GameController(GameView view) {

        this.view = view;
        this.model = new GameModel();
        updateBoardDisplay();

        // Listen for clicks on all 64 squares
        for (int row = 0; row < 8; row++) {

            for (int col = 0; col < 8; col++) {

                final int r = row;
                final int c = col;

                view.addSquareListener(r, c,
                    new ActionListener() {

                        @Override
                        public void actionPerformed(ActionEvent e) {
                            handleSquareClick(r, c);
                        }
                    }
                );
            }
        }

        // Listen for restart button
        view.addRestartListener(e -> restartGame());
    }

    // Handle a square being clicked

    /**
     * Processes a player's click on a board square.
     * Handles piece selection, movement attempts, invalid moves,
     * and updates to the graphical interface.
     *
     * @param row the row index of the selected square
     * @param col the column index of the selected square
     */
    private void handleSquareClick(int row, int col) 
    {
    	if (model.isGameOver()) {
    	    view.setStatus(model.getWinner());
    	    return;
    	}
    	// First click: select a piece
    	if (selectedRow == -1) {

    		Piece piece = model.getPieceAt(row, col);

    		if (piece == null) {
    			view.setStatus("Select a square containing a piece.");
    			return;
    		}

    		if (piece.getColor() != model.getCurrentTurn()) {
    			view.setStatus("That is not your piece!");
    			return;
    		}

    		selectedRow = row;
    		selectedCol = col;

    		view.setSquareSelected(row, col, true);
    		view.setStatus("Piece selected. Choose a destination.");

    	} else {

    		// Second click: attempt to move
    		try {

            model.movePiece(selectedRow, selectedCol, row, col);

            // Refresh the board
            updateBoardDisplay();
          ///////  
            if (model.isGameOver()) {

                view.setStatus(model.getWinner());

            } else {

                view.setTurnLabel(model.getCurrentTurn() + "'s Turn");
                view.setStatus("Move successful!");

            }
            // Update the turn label
            view.setTurnLabel(model.getCurrentTurn() + "'s Turn");

            view.setStatus("Move successful!");

    		} catch (InvalidMoveException e) {

            view.setStatus(e.getMessage());

    		}

    		// Clear selection
    		view.setSquareSelected(selectedRow, selectedCol, false);

    		selectedRow = -1;
    		selectedCol = -1;
    	}
    }


    // Restart selection
    /**
     * Restarts the game by resetting the model, clearing
     * the stored selection, and updating the view.
     */
    private void restartGame() 
	{

		// Reset the model
		model.resetGame();

		// Clear selected square
		selectedRow = -1;
		selectedCol = -1;

		// Refresh the board and piece counts
		updateBoardDisplay();

		// Reset turn and status messages
		view.setTurnLabel("RED's Turn");
		view.setStatus("New game started!");


	}
    

    /**
     * Updates the graphical representation of the board
     * and remaining piece counts to reflect the current
     * state of the game model.
     */
    private void updateBoardDisplay() 
    {

    	for (int row = 0; row < 8; row++) 
    	{
    		for (int col = 0; col < 8; col++) 
    		{
    			Piece piece = model.getPieceAt(row, col);

    			if (piece == null) 
    			{
    				view.setSquareText(row, col, "");
    			} 
    			else if (piece.getColor() == PlayerColor.RED)
    			{
                if (piece instanceof King) 
                {
                    view.setSquareText(row, col, "RK");
                } else 
                {
                    view.setSquareText(row, col, "R");
                }

    			} else {

                if (piece instanceof King) 
                {
                    view.setSquareText(row, col, "BK");
                } else {
                    view.setSquareText(row, col, "B");
                		}
    					}
    		}
    	}
    	view.setPieceCounts(
    		    model.getRedPlayer().getPieceCount(),
    		    model.getBlackPlayer().getPieceCount());
    }

    
}

