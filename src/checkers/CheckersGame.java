

package checkers;

import javax.swing.SwingUtilities;

import checkers.view.GameView;
import checkers.controller.GameController;

/**
 * Serves as the entry point for the two-player Checkers game.
 * Initializes the graphical user interface and controller
 * using the Model-View-Controller design pattern.
 */

public class CheckersGame {

	/**
	 * Launches the Checkers application on the Swing
	 * event dispatch thread.
	 *
	 * @param args command-line arguments (unused)
	 */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create the graphical interface
            GameView view = new GameView();

            // Connect the controller to the view
            new GameController(view);

        });
    }
}
