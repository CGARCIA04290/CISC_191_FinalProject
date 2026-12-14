
package checkers.controller;

import checkers.view.GameView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameController {

    private GameView view;

    // Remember the selected square
    private int selectedRow = -1;
    private int selectedCol = -1;

    public GameController(GameView view) {

        this.view = view;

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
    private void handleSquareClick(int row, int col) {

        // If no square is selected
        if (selectedRow == -1) {

            selectedRow = row;
            selectedCol = col;

            view.setSquareSelected(row, col, true);

            view.setStatus(
                "Selected square: " + row + ", " + col
            );

        } else {

            // Deselect the previous square
            view.setSquareSelected(
                selectedRow, selectedCol, false
            );

            // Select the newly clicked square
            selectedRow = row;
            selectedCol = col;

            view.setSquareSelected(row, col, true);

            view.setStatus(
                "Selected square: " + row + ", " + col
            );
        }
    }

    // Restart selection
    private void restartGame() {

        if (selectedRow != -1) {

            view.setSquareSelected(
                selectedRow, selectedCol, false);
        }

        selectedRow = -1;
        selectedCol = -1;

        view.setStatus("Game restarted successfully!");

        view.setTurnLabel("Red's Turn");

        System.out.println("Restart button clicked!");
    }
}

