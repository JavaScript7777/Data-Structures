import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import javax.swing.Timer;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.Rectangle;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Robot;
import java.awt.Graphics2D;

import java.util.ArrayList;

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
    private int blue = 0;

    /**
     * Array of confetti to be used when you win
     * 
     * @since v1.01
     */
    private ArrayList<Confetti4D> confetti = new ArrayList<Confetti4D>();
    
    /**
     * boolean to enable button functionality
     * 
     * @since v1.01
     */
    private boolean buttonsEnabled = true;

    /**
     * Paints the JFrame with the confetti, 
     * 
     * @param g graghics object for the window
     * @since   v1.01
     */
    @Override
    public void paint(Graphics g) {

            // call original paint method
        super.paint(g);
        
            // set up graphics for future
        Graphics2D g2 = (Graphics2D)g;
        g2.setColor(Color.BLUE);
        g2.translate(getInsets().left, getInsets().top);

            // repeat and draw every confetti
        int lastSize = confetti.size();
        for (int i = 0; i < confetti.size(); i++) {

                // verify correct index if confetti was removed
            if (lastSize != confetti.size()) {
                i--;
            }

                // draw the confetti
            lastSize = confetti.size();
            g2.setColor(confetti.get(i).getColor());
            g2.fill(confetti.get(i).getRect());
            
        }
    }

    /**
     * Constructor method that runs when the game is first begun.
     * 
     * @since v0.01
     */
    public GuessMyColor()
    {

            // launches the frame
        setLayout(new BorderLayout(0, 0));
        initGUI();
        setTitle("Lab03 (Color Guesser)");      
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

    }

    /**
     * Method that will initialize components and add them to the JFrame, creates
     * the labels, buttons, target panel, sample panel, and add event Listeners.
     * 
     * @since v0.01
     */
    private void initGUI()
    {

            // initialize the game title at the top of the GUI
        titleLabel.setText("Guess My Color");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));
        titleLabel.setForeground(new Color(255, 255, 255));
        titleLabel.setBackground(new Color(0, 0, 0));
        titleLabel.setOpaque(true);
        titleLabel.setPreferredSize(new Dimension(300, 50));
        add(titleLabel, BorderLayout.NORTH);

            // create center panel for the target and sample panels
        JPanel centerPanel = new JPanel();
        centerPanel.setPreferredSize(new Dimension(300, 60));

            // create the target panel to display the color that you are trying to match
        targetPanel.setPreferredSize(new Dimension(50, 50));
        generateTargetColor();
        targetPanel.setOpaque(true);

            // add target panel to the center panel
        centerPanel.add(targetPanel);

            // create the sample panel to display the color you are changing
        samplePanel.setPreferredSize(new Dimension(50, 50));
        updateColorSample();
        samplePanel.setOpaque(true);

            // add sample panel to the center panel
        centerPanel.add(samplePanel);
            
            // add center panel to the window
        add(centerPanel, BorderLayout.CENTER);

            // create panel for the buttons at the bottom
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(0, 0, 0));
        buttonPanel.setOpaque(true);
        buttonPanel.setPreferredSize(new Dimension(300, 60));
        
            // create font for characters on the bottons
        Font buttonFont = new Font(Font.MONOSPACED, Font.BOLD, 19);

            // create button that adds red to the sample panel
        JButton moreRedButton = new JButton("+");
        moreRedButton.addActionListener(new MoreRedListener());
        moreRedButton.setBackground(new Color(255, 0, 0));
        moreRedButton.setForeground(new Color(0, 0, 0));
        moreRedButton.setFocusPainted(false);
        moreRedButton.setFont(buttonFont);

            // adds the button to add red to the sample panel to the window
        buttonPanel.add(moreRedButton);

            // create button that removes red from the sample panel
        JButton lessRedButton = new JButton("-");
        lessRedButton.addActionListener(new LessRedListener());
        lessRedButton.setBackground(new Color(128, 0, 0));
        lessRedButton.setForeground(new Color(255, 255, 255));
        lessRedButton.setFocusPainted(false);
        lessRedButton.setFont(buttonFont);

            // adds the button to remove red from the sample panel to the window
        buttonPanel.add(lessRedButton);
        
            // creates button that adds green to the sample panel
        JButton moreGreenButton = new JButton("+");
        moreGreenButton.addActionListener(new MoreGreenListener());
        moreGreenButton.setBackground(new Color(0, 255, 0));
        moreGreenButton.setForeground(new Color(0, 0, 0));
        moreGreenButton.setFocusPainted(false);
        moreGreenButton.setFont(buttonFont);

            // adds the button to add green to the sample panel to the window
        buttonPanel.add(moreGreenButton);

            // creates button that removes green from the sample panel
        JButton lessGreenButton = new JButton("-");
        lessGreenButton.addActionListener(new LessGreenListener());
        lessGreenButton.setBackground(new Color(0, 128, 0));
        lessGreenButton.setForeground(new Color(255, 255, 255));
        lessGreenButton.setFocusPainted(false);
        lessGreenButton.setFont(buttonFont);

            // adds the button to remove green from the sample panel to the window
        buttonPanel.add(lessGreenButton);
        
            // creates button that adds blue to the sample panel
        JButton moreBlueButton = new JButton("+");
        moreBlueButton.addActionListener(new MoreBlueListener());
        moreBlueButton.setBackground(new Color(0, 0, 255));
        moreBlueButton.setForeground(new Color(0, 0, 0));
        moreBlueButton.setFocusPainted(false);
        moreBlueButton.setFont(buttonFont);

            // adds the button to add blue to the sample panel to the window
        buttonPanel.add(moreBlueButton);

            // creates button that removes blue from the sample panel
        JButton lessBlueButton = new JButton("-");
        lessBlueButton.addActionListener(new LessBlueListener());
        lessBlueButton.setBackground(new Color(0, 0, 128));
        lessBlueButton.setForeground(new Color(255, 255, 255));
        lessBlueButton.setFocusPainted(false);
        lessBlueButton.setFont(buttonFont);

            // adds the button to remove blue from the sample panel to the window
        buttonPanel.add(lessBlueButton);

            // adds button panel to the window at the bottom
        add(buttonPanel, BorderLayout.SOUTH);

    }

    /**
     * Updates the sample panel with the new rgb the user made
     * 
     * @since v0.01
     */
    private void updateColorSample()
    {

            // set background of sample panel to the current rgb values
        samplePanel.setBackground(new Color(red, green, blue));
        
            // if the sample and target panel colors match
        if (samplePanel.getBackground().equals(targetPanel.getBackground())) {
            
                // do not let the user change the color while confetti is going
            buttonsEnabled = false;
        
                // add 30 confetti objects to the confetti array
            for (int i = 0; i < 30; i++) {
                confetti.add(new Confetti4D());
            }
            
                // refresh screen 30 times per second while there is confetti
            Timer confettiTimer = new Timer(33, e -> {

                    // repaints the frame
                this.repaint();

                    // checks if no confetti are left
                if (confetti.size() == 0) {

                        // prepare frame for new game
                    JOptionPane.showMessageDialog(null, "You Won! The color was r: " + red + " b: " + blue + " g: " + green);
                    red = 0;
                    green = 0;
                    blue = 0;
                    updateColorSample();
                    generateTargetColor();
                    buttonsEnabled = true;

                        // Stop the timer from repeating again
                    ((Timer)e.getSource()).stop();

                }

            });
            confettiTimer.start();
        }

    }

    /**
     * Sets the target panel to a random color
     * 
     * @since v0.01
     */
    private void generateTargetColor()
    {

            // Generate colors untill it is not black, the same as the sample panel
        do {
        
                // Generate random rgb values
            targetRed = (int)Math.floor(Math.random()*17)*15;
            targetGreen = (int)Math.floor(Math.random()*17)*15;
            targetBlue = (int)Math.floor(Math.random()*17)*15;

                // Set background rgb of sample panel to the generated rgb values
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
         * @param e the event that caused the action
         * @since v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {

                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // increments the red value of the sample panel by 15
                red = Math.min(255, red + 15);
                updateColorSample();

            }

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
         * @param e the event that caused the action
         * @since v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {

                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // decrements the red value of the sample panel by 15
                red = Math.max(0, red-15);
                updateColorSample();

            }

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
         * @param e the event that caused the action
         * @since v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {

                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // increments the green value of the sample panel by 15
                green = Math.min(255, green+15);
                updateColorSample();

            }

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
         * @param e the event that caused the action
         * @since v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {

                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // decrements the green value of the sample panel by 15
                green = Math.max(0, green-15);
                updateColorSample();

            }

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
         * @param e the event that caused the action
         * @since v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {

                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // increments the blue value of the sample panel by 15
                blue = Math.min(255, blue+15);
                updateColorSample();

            }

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
         * @param e the event that caused the action
         * @since   v0.01
         */
        @Override
        public void actionPerformed(ActionEvent e)
        {
        
                // only does action if buttons are enabled
            if (buttonsEnabled) {

                    // decrements the blue value of the sample panel by 15
                blue = Math.max(0, blue-15);
                updateColorSample();

            }

        }

    }

    /**
     * Main method, launching the game in disatch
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
    
    /**
     * Confetti4D objects represent a confetti falling over time. Each object
     * is initialized to a random color, fall speed, width, height, x location,
     * and y location. The confetti is represented by a Rectangle which is where
     * the y value is calculated by elasped time and the speed of the confetti.
     * 
     * @author  JavaScript7777
     * @version v1.00
     * @see     java.awt.Rectangle
     * @since   v1.01
     */
    public class Confetti4D {
    
        /**
         * The width of this object, initialized randomly between 5 and 10 pixels
         * 
         * @since v1.01
         */
        private int width;

        /**
         * The height of this object, initialized randomly between 5 and 10 pixels
         * 
         * @since v1.01
         */
        private int height;

        /**
         * The x location of the top left corner for this object
         * 
         * @since v1.01
         */
        private int x;

        /**
         * The strating height of this object
         * 
         * @since v1.01
         */
        private int yInitial;

        /**
         * The time at which the constructor was called for this object
         * 
         * @since v1.01
         */
        private long timeInitial;

        /**
         * The color of this confetti. Initialized to red, green, and blue
         * values each being randomly full or no brightness.
         * 
         * @since v1.01
         */
        private Color color;

        /**
         * Equals the pixels per millisecond. Initial initialized somewhere
         * between .1 and .2 pixels per millisecond.
         * 
         * @since v1.01
         */
        private double speedFactor;
        
        /**
         * Contructs a confetti object with a random width, height, speed,
         * x location, y location, color.
         * 
         * @since v1.01
         */
        public Confetti4D() {

                // initialize instance variables
            width = ((int)(Math.random()*5))+5;
            height = ((int)(Math.random()*5))+5;
            x = (int)(Math.random()*(300-width));
            yInitial = -(int)(Math.random()*170);
            timeInitial = System.currentTimeMillis();
            color = new Color((int)(Math.random()*2)*255, (int)(Math.random()*2)*255, (int)(Math.random()*2)*255);
            speedFactor = Math.random()/10+.1;

        }
        
        /**
         * Returns this confetti as a rectangle at that point in time
         * 
         * @return this confetti as a rectangle at time it was called
         * @since  v1.01
         */
        public Rectangle getRect() {

                // Calculate y value based on elasped time and speed
            int timeElasped = (int)(System.currentTimeMillis()-timeInitial);
            int y = yInitial+(int)(timeElasped*speedFactor);

                // Removes this confetti from the array if it is off-screen
            if (y > 170) {
               confetti.remove(this);
            }

                // Returns calculated rectangle
            return new Rectangle(x, y, width, height);

        }
        

        /**
         * Method to get the color of this confetti
         *  
         * @return The color of this confetti
         * @since  v1.01
         */
        public Color getColor() {

                // return the color instance variable of this confetti object
            return color;

        }
        
    }

}