

package checkers;

import javax.swing.SwingUtilities;

import checkers.view.GameView;
import checkers.controller.GameController;

public class CheckersGame {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Create the graphical interface
            GameView view = new GameView();

            // Connect the controller to the view
            new GameController(view);

        });
    }
}
