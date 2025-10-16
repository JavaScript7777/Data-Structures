import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.JPanel;

import java.util.concurrent.CountDownLatch;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Robot;
import java.awt.Color;
import javax.swing.UIManager;
import java.awt.EventQueue;

/**
 * Creates a game where there are 9 buttons. Each button when pressed
 * will also toggle buttons surounding it. I order to win, the goal is
 * to turn the outer lights on and the middle light off.
 * <p>
 * <br>
 *     What happens if the following lights are pressed:
 *         MIDDLE: toggles itself and edge lights
 *         EDGE:   toggles itself and the corner lights on either side of it
 *         CORNER: toggles itself and all bordering lights, including the middle light
 * </br>
 * 
 * @author  unknown
 * @author  JavaScript7777
 * @version v1.00
 */
public class Framed extends JFrame
{

    /**
     * The number of light buttons across and down the grid is
     * 
     * @since v1.00
     */
    private static final int GRIDSIZE = 3;

    /**
     * The 2d array that holds all of the light buttons
     * 
     * @since v1.00
     */
    private LightButton[][] lightButton = new LightButton[GRIDSIZE][GRIDSIZE];
    
    /**
     * Hold if the buttons are usable, false during new game generation
     * 
     * @since v1.00
     */
    private boolean buttonsEnabled = true;

    /**
     * Sole constructor of the framed game;
     * 
     * @since v1.00
     */
    public Framed()
    {

            // initialize the GUI
        initGUI();
        setTitle("Framed");
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        newGame();

    }

    /**
     * Initializes contents of the game
     * 
     * @since v1.00
     */
    public void initGUI()
    {  

            // initialize and add the game title
        TitleLabel titleLabel = new TitleLabel("Framed");
        add(titleLabel, BorderLayout.NORTH);
        
            // initialize the center panel for buttons
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(0, 0, 0));
        centerPanel.setLayout(new GridLayout(3, 3));
        
            // loop throw rows
        for (int i = 0; i < 3; i++) {

                // loop threw columns
            for (int j = 0; j < 3; j++) {

                    // initialize buttons
                lightButton[i][j] = new LightButton(i, j);
                lightButton[i][j].addActionListener(new ToggleListener());
                centerPanel.add(lightButton[i][j]);

            }

        }

            // adds the center panel with buttons
        add(centerPanel);
        
    }

    /**
     * Class to control button presses
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
     */
    public class ToggleListener implements ActionListener
    {

        /**
         * Registers an action event as a button press
         * 
         * @param e the object that caused this event
         */
        public void actionPerformed(ActionEvent e)
        {

                // skips action if the buttons are enabled
            if (buttonsEnabled) {
            
                   // get button that was pressed
               LightButton button = (LightButton)e.getSource();
   
                   // toggle the button and corresponding buttons
               toggleLights(button.getRow(), button.getCol());
               
                   // end the game if it is done
               endGameIfDone();
            
            }
            
        }

    }

    /**
     * This checks if the game is done and if so, ends the game
     * 
     * @since v1.00
     */
    private void endGameIfDone() {

            // check wether the game is done
        boolean done = isWinCondition();

            // if done then goes to end game dialog
        if(done) {

                // end game dialog
            String message = "Congrats! You Won! Do you want to play again?";
            int option = JOptionPane.showConfirmDialog(this, message, "Play Again?", JOptionPane.YES_NO_OPTION);
            if(option == JOptionPane.YES_OPTION)
                newGame();
            else
                System.exit(0);

        }

    }

    /**
     * Checks wether th win condition is met, bordering
     * lightbuttons on, midddle off
     * 
     * @return if the game matches the win condition
     * @since  v1.00
     */
    private boolean isWinCondition() {

            // loop through each row to ensure win condition
        for (LightButton[] row:lightButton) {

                // loops through each button per row to ensure win condition
            for (LightButton check:row) {

                    // boolean logic to determine wether this button is correct
                boolean lit = check.isLit();
                boolean middle = check.getRow() == 1 && check.getCol() == 1;
                boolean satisfactory = lit ^ middle;  

                    // if the button is correct
                if (satisfactory) {

                        // check next button
                    continue;

                    // if the button is wrong
                } else {

                        // return that the win condition is not met
                    return false;

                }

            }

        }

            // return true if all elements are correct
        return true;
    }

    /**
     * Generates a new random solveable light board
     * 
     * @since v1.00
     */
    private void newGame() {

            new Thread(() -> {
                
                    // disables buttons during animation
                buttonsEnabled = false;

                    // catch thread exceptions
                try{

                        // loops through button rows
                    for (LightButton[] row:lightButton) {

                            // loops through buttons in rows
                        for (LightButton button:row) {

                                // turns on all buttons
                            button.turnOn();

                        }

                    }

                        // pauses with all buttons on for a quarter second
                    Thread.sleep(250);

                        // turns off middle light
                    lightButton[1][1].turnOff();

                        // pauses with correct win condition for a quarter second
                    Thread.sleep(250);

                        // loops 30 times +1 if ends on the win condition
                    for (int i = 0; i < 30 || isWinCondition(); i++) {

                            // makes a random move and pauses for 1, 20th of a second
                        randomMove();
                        Thread.sleep(50);

                    }

                    // catches thread exceptions
                } catch (Exception e) {}
                
                    // enables buttons after sequence
                buttonsEnabled = true;

                // starts the current thread
            }).start();
        
    }

    /**
     * makes a random move on the light board
     * 
     * @since v1.00
     */
    public void randomMove() {

            // makes a random move
        toggleLights((int)(Math.random()*3), (int)(Math.random()*3));

    }

    /**
     * Toggles lights according to game specifications
     */
    private void toggleLights(int row, int col)
    {
        
            // toggles the light itself
        lightButton[row][col].toggle();

            // checks if middle light
        if (row == 1 && col == 1) {

                // toggles middle and bordering edge lights
            lightButton[0][1].toggle();
            lightButton[1][0].toggle();
            lightButton[2][1].toggle();
            lightButton[1][2].toggle();

            // mathematically determines if it is a corner light
        } else if ((row+col)%2 == 0) {

                // toggles center and sourounding edge lights
            lightButton[1][1].toggle();
            lightButton[row][1].toggle();
            lightButton[1][col].toggle();

            // determines if a left or right edge light
        } else if (row == 1) {

                // toggles bordering corner lights
            lightButton[0][col].toggle();
            lightButton[2][col].toggle();

            // determines if a top or bottom edge light
        } else if (col == 1) {

                // toggles bordering corners
            lightButton[row][0].toggle();
            lightButton[row][2].toggle();

        }

    }

    /**
     * Main method for running the light game
     * 
     * @param arg arguements for the program, don't affect the program
     * @since v1.00
     */
    public static void main(String[] arg)
    {

        try {
            String className = UIManager.getCrossPlatformLookAndFeelClassName();
            UIManager.setLookAndFeel(className);
        }
        catch (Exception e) {}
        
        EventQueue.invokeLater( new Runnable() {
            public void run() 
            {
                new Framed();
            }
        });

    }

}