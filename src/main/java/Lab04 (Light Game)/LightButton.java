import javax.swing.JButton;

import java.awt.Color;
import java.awt.Dimension;

/**
 * Light buttons for the light button game. I either lit or not lit.
 * 
 * @author  unknown
 * @author  JavaScript7777
 * @see     Framed
 * @version v0.01
 */
public class LightButton extends JButton
{

    /**
     * The preffered width and height of the button.
     * 
     * @since v0.01
     */
    private static final int MAXSIZE = 50;

    /**
     * The row which this light button lies on.
     * 
     * @since v0.01
     */
    private int row = 0;

    /**
     * The column which this light button lies on.
     * 
     * @since v0.01
     */
    private int col = 0;

    /**
     * Sole constructor of a light button, creates button that
     * recognizes its row and column locations as the given values.
     * 
     * @since v0.01
     */
    public LightButton(int r, int c)
    {
      
            // recognize the location of this button
        row = r;
        col = c;

            // set size of the light button
        setPreferredSize(new Dimension(MAXSIZE, MAXSIZE));
        
            // turns the light button on
        turnOn();
        
    }
   
    /**
     * Returns the row number, recognized upon initialization.
     * 
     * @return The row of this light button
     * @since  v0.01
     */
    public int getRow()
    {

            // return the row this button recognizes
        return row;

    }
   
    /**
     * Returns the column number, recognized upon initialization
     * 
     * @return The column of this light button
     * @since  v0.01
     */
    public int getCol()
    {

            // return the column this button recognizes
        return col;

    }
   
    /**
     * Turns the background color to red to display as lit.
     * 
     * @since v0.01
     */
    public void turnOn()
    {
      
            // sets this button to red
        setBackground(new Color(255, 0, 0));

    }

    /**
     * Turns the background color to black to display as off.
     * 
     * @since v0.01
     */
    public void turnOff()
    {

            // sets this button to black
        setBackground(new Color(0, 0, 0));

    }
   
    /**
     * Returns true/false if the light is lit or not, true for on.
     * 
     * @return true for lit, false for off
     * @since  v0.01
     */
    public boolean isLit()
    {

            // get color and return wether it is lit (red)
        Color color = getBackground();
        return color.equals(new Color(255, 0, 0));

    }
   
    /**
     * Toggles a light on or off depending on if it is lit or not,
     * reverses the state.
     * 
     * @since v0.01
     */
    public void toggle()
    {
      
            // check if this light button is on
        if (isLit()) {

                // turn off if lit
            turnOff();

        } else {

                // turn on if off
            turnOn();

        }

    }

}