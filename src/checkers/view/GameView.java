
package checkers.view;

import java.awt.*;
import javax.swing.BorderFactory;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.Color;

//LO 7: GUI and event-driven programming.
//Java Swing components are used to create an
//interactive graphical user interface.

/**
 * Represents the graphical view of the Checkers game.
 * Uses Java Swing to display the board, pieces, player turns,
 * piece counts, status messages, and restart button.
 */
public class GameView extends JFrame {

    // Board dimensions
    private static final int SIZE = 8;

    // Store all 64 square buttons
    private JButton[][] squares = new JButton[SIZE][SIZE];

    // Information displayed to players
    private JLabel turnLabel;
    private JLabel statusLabel;

    // Restart button
    private JButton restartButton;
    
    private JLabel redCountLabel;
    private JLabel blackCountLabel;
    
   


    /**
     * Constructs and displays the Checkers game window,
     * including the interactive board and game information.
     */
    public GameView() {

    setTitle("Two Player Checkers");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout(10, 10));

    // Initialize labels BEFORE adding them to panels
    turnLabel = new JLabel("Red's Turn");
    redCountLabel = new JLabel("Red Pieces: 12");
    blackCountLabel = new JLabel("Black Pieces: 12");

    turnLabel.setFont(new Font("Arial", Font.BOLD, 22));

    // Top panel
    JPanel topPanel = new JPanel(new GridLayout(2, 1));

    topPanel.add(turnLabel);

    JPanel countPanel = new JPanel();

    countPanel.add(redCountLabel);
    countPanel.add(blackCountLabel);

    topPanel.add(countPanel);

    add(topPanel, BorderLayout.NORTH);

    // Create the checkerboard
    JPanel boardPanel = new JPanel(
        new GridLayout(SIZE, SIZE)
    );

    for (int row = 0; row < SIZE; row++) {

        for (int col = 0; col < SIZE; col++) {

            JButton square = new JButton();

            square.setFont(
                new Font("Arial", Font.BOLD, 24)
            );

            square.setFocusPainted(false);
            square.setOpaque(true);
            square.setContentAreaFilled(true);

            // Alternate square colors
            if ((row + col) % 2 == 0) {
                square.setBackground(new Color(238, 216, 180));
            } else {
                square.setBackground(new Color(120, 75, 45));
            }

            squares[row][col] = square;
            boardPanel.add(square);
        }
    }

    add(boardPanel, BorderLayout.CENTER);

    // Bottom panel
    JPanel bottomPanel = new JPanel(new BorderLayout());

    statusLabel = new JLabel("Welcome to Checkers!");
    restartButton = new JButton("Restart Game");

    bottomPanel.add(statusLabel, BorderLayout.CENTER);
    bottomPanel.add(restartButton, BorderLayout.EAST);

    add(bottomPanel, BorderLayout.SOUTH);

    setSize(650, 700);
    setLocationRelativeTo(null);
    setVisible(true);
}


    // Allow controller to listen for square clicks
    /**
     * Registers an action listener for a specified board square.
     *
     * @param row the row index of the square
     * @param col the column index of the square
     * @param listener the action listener to register
     */
    public void addSquareListener(int row, int col, ActionListener listener) {

        squares[row][col].addActionListener(listener);
    }

    // Change the appearance of a square



    /**
     * Updates the displayed piece at a specified board position.
     * Displays regular pieces and kings using different symbols
     * and colors.
     *
     * @param row the row index of the square
     * @param col the column index of the square
     * @param text the piece identifier (R, B, RK, BK),
     *             or an empty string for an empty square
     */
    public void setSquareText(int row, int col, String text) {

    squares[row][col].setText("");

    if (text.equals("R") || text.equals("RK")) {

        squares[row][col].setForeground(Color.RED);
        squares[row][col].setText(text.equals("RK") ? "♛" : "●");

    } else if (text.equals("B") || text.equals("BK")) {

        squares[row][col].setForeground(Color.BLACK);
        squares[row][col].setText(text.equals("BK") ? "♛" : "●");

    }

    squares[row][col].setFont(
        new java.awt.Font("Arial", java.awt.Font.BOLD, 42)
    );
}

    // Highlight a selected square
    /**
     * Highlights a selected board square or restores
     * its original background color.
     *
     * @param row the row index of the square
     * @param col the column index of the square
     * @param selected true to highlight the square;
     *                 false to restore its original color
     */
    public void setSquareSelected(int row, int col,
                                  boolean selected) {

        if (selected) {
            squares[row][col].setBackground(Color.YELLOW);
        } else if ((row + col) % 2 == 0) {
            squares[row][col].setBackground(
                new Color(238, 216, 180)
            );
        } else {
            squares[row][col].setBackground(
                new Color(120, 75, 45)
            );
        }
        squares[row][col].setOpaque(true);
        squares[row][col].setContentAreaFilled(true);
    }

    // Update whose turn it is
    /**
     * Updates the label indicating the current player's turn.
     *
     * @param text the turn information to display
     */
    public void setTurnLabel(String text) {
        turnLabel.setText(text);
    }

    // Display game messages
    /**
     * Updates the status message displayed to the players.
     *
     * @param text the status message to display
     */
    public void setStatus(String text) {
        statusLabel.setText(text);
    }

    // Allow controller to listen for restart clicks
    /**
     * Registers an action listener for the restart button.
     *
     * @param listener the action listener to register
     */
    public void addRestartListener(ActionListener listener) {
        restartButton.addActionListener(listener);
    }
    
    /**
     * Updates the displayed number of remaining pieces
     * for each player.
     *
     * @param redCount the number of remaining red pieces
     * @param blackCount the number of remaining black pieces
     */
    public void setPieceCounts(int redCount, int blackCount) {

        redCountLabel.setText("Red Pieces: " + redCount);

        blackCountLabel.setText("Black Pieces: " + blackCount);
    }
    
}

