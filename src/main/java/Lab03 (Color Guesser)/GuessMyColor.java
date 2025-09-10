import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

/**
 * This creates a JFrame with 2 colored rectangles, one
 * starts as a random color the other starts as black.
 * The goal is to match the color of the black rectangle
 * to the color of the random rectangle using the red,
 * green, and blue buttons at the bottom.
 * 
 * @author  Unknown
 * @author  JavaScript7777
 * @version v0.02
 * @since   v0.01
 */
public class GuessMyColor extends JFrame
{

    /**
     * The panel the User tries adjusting to match targetPanel
     * 
     * @since v0.01
     */
    private JPanel samplePanel = new JPanel();

    /**
     * The panel displaying the goal color of the samplePanel
     * 
     * @since v0.01
     */
    private JPanel targetPanel = new JPanel();

    /**
     * Label at top reading Guess My Color
     * 
     * @since v0.01
     */
    private JLabel titleLabel = new JLabel();

    /**
     * The red value of the targetPanel
     * 
     * @since v0.01
     */
    private int targetRed = 0;

    /**
     * The green value of the targetPanel
     * 
     * @since v0.01
     */
    private int targetGreen = 0;

    /**
     * The blue value of the targetPanel
     * 
     * @since v0.01
     */
    private int targetBlue = 0;

    /**
     * The red value of the samplePanel
     * 
     * @since v0.01
     */
    private int red = 0;

    /**
     * The green value of the samplePanel
     * 
     * @since v0.01
     */
    private int green = 0;

    /**
     * The blue value of the samplePanel
     * 
     * @since v0.01
     */
    private int blue= 0;

    /**
     * Constructor method that runs when the game is first begun.
     * 
     * @since v0.01
     */
    public GuessMyColor()
    {

        initGUI(); //initializes all of the components and adds them to the JFrame.
        setTitle("Guess My Color");      
        pack(); // defined in Window class in Java and it sizes the frame so that all its contents are at or above their preferred sizes.
        setLocationRelativeTo(null);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        generateTargetColor(); //will generate a random color for the user to try to match.

    }

    /**
     * Method that will initialize components and add them to the JFrame, creates
     * the labels, buttons, target panel, sample panel, and add event Listeners.
     * 
     * @since v0.01
     */
    private void initGUI()
    {

    }

    /**
     * Updates the sample panel with the new rgb the user made
     * 
     * @since v0.01
     */
    private void updateColorSample()
    {

    }

    /**
     * Sets the target panel to a random color
     * 
     * @since v0.01
     */
    private void generateTargetColor()
    {

    }

    /**
     * Listener for the more red button, adds red
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class MoreRedListener implements ActionListener
    {

        /**
         * Adds some amount to sample panel red value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the less red button, removes red
     * from the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class LessRedListener implements ActionListener
    {

        /**
         * Removes some amount to sample panel red value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the more green button, adds green
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class MoreGreenListener implements ActionListener
    {

        /**
         * Adds some amount to sample panel green value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the less green button, removes green
     * removes the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class LessGreenListener implements ActionListener
    {

        /**
         * Removes some amount to sample panel green value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the more blue button, adds blue
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class MoreBlueListener implements ActionListener
    {

        /**
         * Adds some amount to sample panel blue value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the less blue button, removes blue
     * from the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    private class LessBlueListener implements ActionListener
    {

        /**
         * Removes some amount to sample panel blue value
         * 
         * @since v0.01
         */
        public void actionPerformed(ActionEvent e)
        {

        }

    }

    /**
     * Listener for the more red button, adds red
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v0.02
     * @since   v0.01
     */
    public static void main(String[] arg)
    {

            // Launches the game in the dispatch thread of the system event queue
        EventQueue.invokeLater(
            new Runnable() {
                public void run()
                {
                    new GuessMyColor();
                }
            });

    }

}