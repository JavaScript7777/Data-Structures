import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Point;

/**
 * Holds universal constants used by either Calculator
 * or CalculatorDriver
 * 
 * @author  JavaScript7777
 * @version v0.08 - partially tested
 * @see     Calculator
 * @see     CalculatorDriver
 * @since   v0.02 - untested
 */
public class Constants {

    /**
     * Initial size of the content portion of the frame
     * 
     * @since v0.02 - untested
     */
    public static final Dimension FRAME_SIZE = new Dimension(500, 250);

    /**
     * The Origin of the point grid
     * 
     * @since v0.02 - untested
     */
    public static final Point ORIGIN = new Point(0, 0);

    /**
     * Initial Location of the frame on the screen
     * 
     * @since v0.02 - untested
     */
    public static final Point FRAME_LOCATION = new Point(100, 100);

    /**
     * The rectangle encompassing the entire content pane of the frame
     * 
     * @since v0.02 - untested
     */
    public static final Rectangle CONTENT_PANE_AREA = new Rectangle(ORIGIN, FRAME_SIZE);

    /**
     * The title of the frame
     * 
     * @since v0.02 - untested
     */
    public static final String FRAME_TITLE = "Lab02 (Calculator)";

    /**
     * The visibility of the frame
     * 
     * @since v0.02 - untested
     */
    public static final boolean FRAME_VISIBILITY = true;

}