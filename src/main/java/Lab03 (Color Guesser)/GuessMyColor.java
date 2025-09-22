import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.BorderLayout;

/**
 * This creates a JFrame with 2 colored rectangles, one
 * starts as a random color the other starts as black.
 * The goal is to match the color of the black rectangle
 * to the color of the random rectangle using the red,
 * green, and blue buttons at the bottom.
 * 
 * @author  Unknown
 * @author  JavaScript7777
 * @version v1.00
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

            // Launches the frame
        setLayout(new BorderLayout(0, 0));
        initGUI();
        setTitle("Lab03 (Color Guesser)");      
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        generateTargetColor();

    }

    /**
     * Method that will initialize components and add them to the JFrame, creates
     * the labels, buttons, target panel, sample panel, and add event Listeners.
     * 
     * @since v0.01
     */
    private void initGUI()
    {

            // Initialize the game title at the top of the GUI
        titleLabel.setText("Guess My Color");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));
        titleLabel.setForeground(new Color(255, 255, 255));
        titleLabel.setBackground(new Color(0, 0, 0));
        titleLabel.setOpaque(true);
        titleLabel.setPreferredSize(new Dimension(300, 50));
        add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setPreferredSize(new Dimension(300, 60));

        targetPanel.setPreferredSize(new Dimension(50, 50));
        generateTargetColor();
        targetPanel.setOpaque(true);
        centerPanel.add(targetPanel);

        samplePanel.setPreferredSize(new Dimension(50, 50));
        updateColorSample();
        samplePanel.setOpaque(true);
        centerPanel.add(samplePanel);

        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(0, 0, 0));
        buttonPanel.setOpaque(true);
        buttonPanel.setPreferredSize(new Dimension(300, 60));
        
        Font buttonFont = new Font(Font.MONOSPACED, Font.BOLD, 19);

        JButton moreRedButton = new JButton("+");
        moreRedButton.addActionListener(new MoreRedListener());
        moreRedButton.setBackground(new Color(255, 0, 0));
        moreRedButton.setForeground(new Color(0, 0, 0));
        moreRedButton.setFocusPainted(false);
        moreRedButton.setFont(buttonFont);
        buttonPanel.add(moreRedButton);

        JButton lessRedButton = new JButton("-");
        lessRedButton.addActionListener(new LessRedListener());
        lessRedButton.setBackground(new Color(128, 0, 0));
        lessRedButton.setForeground(new Color(255, 255, 255));
        lessRedButton.setFocusPainted(false);
        lessRedButton.setFont(buttonFont);
        buttonPanel.add(lessRedButton);
        
        JButton moreGreenButton = new JButton("+");
        moreGreenButton.addActionListener(new MoreGreenListener());
        moreGreenButton.setBackground(new Color(0, 255, 0));
        moreGreenButton.setForeground(new Color(0, 0, 0));
        moreGreenButton.setFocusPainted(false);
        moreGreenButton.setFont(buttonFont);
        buttonPanel.add(moreGreenButton);

        JButton lessGreenButton = new JButton("-");
        lessGreenButton.addActionListener(new LessGreenListener());
        lessGreenButton.setBackground(new Color(0, 128, 0));
        lessGreenButton.setForeground(new Color(255, 255, 255));
        lessGreenButton.setFocusPainted(false);
        lessGreenButton.setFont(buttonFont);
        buttonPanel.add(lessGreenButton);
        
        JButton moreBlueButton = new JButton("+");
        moreBlueButton.addActionListener(new MoreBlueListener());
        moreBlueButton.setBackground(new Color(0, 0, 255));
        moreBlueButton.setForeground(new Color(0, 0, 0));
        moreBlueButton.setFocusPainted(false);
        moreBlueButton.setFont(buttonFont);
        buttonPanel.add(moreBlueButton);

        JButton lessBlueButton = new JButton("-");
        lessBlueButton.addActionListener(new LessBlueListener());
        lessBlueButton.setBackground(new Color(0, 0, 128));
        lessBlueButton.setForeground(new Color(255, 255, 255));
        lessBlueButton.setFocusPainted(false);
        lessBlueButton.setFont(buttonFont);
        buttonPanel.add(lessBlueButton);

        add(buttonPanel, BorderLayout.SOUTH);

    }

    /**
     * Updates the sample panel with the new rgb the user made
     * 
     * @since v0.01
     */
    private void updateColorSample()
    {

        samplePanel.setBackground(new Color(red, green, blue));

    }

    /**
     * Sets the target panel to a random color
     * 
     * @since v0.01
     */
    private void generateTargetColor()
    {

        do {
        
            targetRed = (int)Math.floor(Math.random()*15)*17;
            targetGreen = (int)Math.floor(Math.random()*15)*17;
            targetBlue = (int)Math.floor(Math.random()*15)*17;
            targetPanel.setBackground(new Color(targetRed, targetGreen, targetRed));
        
        } while (targetRed == 0 && targetGreen == 0 && targetBlue == 0);

    }

    /**
     * Listener for the more red button, adds 15 red
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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

            red = Math.min(255, red + 15);
            updateColorSample();

        }

    }

    /**
     * Listener for the less red button, removes 15 red
     * from the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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

            red = Math.max(0, red-15);
            updateColorSample();

        }

    }

    /**
     * Listener for the more green button, adds 15 green
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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

            green = Math.min(255, green+15);
            updateColorSample();

        }

    }

    /**
     * Listener for the less green button, removes 15 green
     * removes the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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

            green = Math.max(0, green-15);
            updateColorSample();

        }

    }

    /**
     * Listener for the more blue button, adds 15 blue
     * to the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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

            blue = Math.min(255, blue+15);
            updateColorSample();

        }

    }

    /**
     * Listener for the less blue button, removes 15 blue
     * from the sample panel color
     * 
     * @author  Unknown
     * @author  JavaScript7777
     * @version v1.00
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
        
            blue = Math.max(0, blue-15);
            updateColorSample();

        }

    }

    /**
     * Main methods, launching the game in disatch
     * thread of the system event queue
     * 
     * @since v0.01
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