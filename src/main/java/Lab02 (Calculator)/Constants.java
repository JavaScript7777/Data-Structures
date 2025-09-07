import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Point;
import java.awt.Color;
import java.awt.Font;

/**
 * Holds universal constants used by either Calculator
 * or CalculatorDriver
 * 
 * @author  JavaScript7777
 * @version v1.02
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
    public static final Dimension FRAME_SIZE = new Dimension(700, 120);

    /**
     * Half of the frame size, split hotdog style, for top and center panel
     * 
     * @since v1.02
     */
    public static final Dimension HALF_FRAME_SIZE = new Dimension(700, 60);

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

    /**
     * The resizability of the frame
     * 
     * @since v1.01 - untested
     */
    public static final boolean FRAME_RESIZABLITY = false;

    /**
     * Vertical gap between border layout sections
     * 
     * @since v1.0 - untested
     */
    public static final int VERTICAL_GAP = 0;

    /**
     * Horizontal gap between border layout sections
     * 
     * @since v1.0 - untested
     */
    public static final int HORIZONTAL_GAP = 0;

    /**
     * Editablility for input text fields
     * 
     * @since v1.0 - untested
     */
    public static final boolean EDITABLE_INPUT = true;

    /**
     * Label text for Input 1
     * 
     * @since v1.0 - untested
     */
    public static final String INPUT1_LABEL_TEXT = "Input 1:";

    /**
     * Input 1 text field initial text
     * 
     * @since v1.0 - untested
     */
    public static final String INITIAL_INPUT1_FIELD_TEXT = "12345";

    /**
     * Label text for input 2 text label
     * 
     * @since v1.0 - untested
     */
    public static final String INPUT2_LABEL_TEXT = "Input 2:";

    /**
     * Input 2 text field initial text
     * 
     * @since v1.0 - untested
     */
    public static final String INITIAL_INPUT2_FIELD_TEXT = "67890";
    
    /**
     * Editability for output text fields
     * 
     * @since v1.0 - untested
     */
    public static final boolean EDITABLE_OUTPUT = false;

    /**
     * Text field for output label
     * 
     * @since v1.0 - untested
     */
    public static final String OUTPUT_LABEL_TEXT = "Answer:";

    /**
     * Initial text for output text field
     * 
     * @since v1.0 - untested
     */
    public static final String INITIAL_OUTPUT_FIELD_TEXT = "0000000000";

    /**
     * Label text for the addition button
     * 
     * @since v1.0 - untested
     */
    public static final String ADDITION_BUTTON_LABEL = "+";

    /**
     * Label text for the subtraction button
     * 
     * @since v1.0 - untested
     */
    public static final String SUBTRACTION_BUTTON_LABEL = "-";

    /**
     * Label text for the multiplication button
     * 
     * @since v1.0 - untested
     */
    public static final String MULTIPLICATION_BUTTON_LABEL = "x";

    /**
     * Label text for the division button
     * 
     * @since v1.0 - untested
     */
    public static final String DIVISION_BUTTON_LABEL = "/";

    /**
     * Label text for the modulus button
     * 
     * @since v1.0 - untested
     */
    public static final String MODULUS_BUTTON_LABEL = "%";

    /**
     * Label text for the reset button
     * 
     * @since v1.0 - untested
     */
    public static final String RESET_BUTTON_LABEL = "Reset";

    /**
     * The color of the north panel
     * 
     * @since v1.01 - untested
     */
    public static final Color NORTH_PANEL_COLOR = new Color(0, 255, 0);

    /**
     * The color of the center (bottom) panel
     * 
     * @since v1.01 - untested
     */
    public static final Color CENTER_PANEL_COLOR = new Color(255, 0, 0);

    /**
     * The size of the functions in the center (bottom) panel
     * 
     * @since v1.01 - untested
     */
    public static final Dimension FUNCTION_BUTTON_SIZE = new Dimension(50, 50);

    /**
     * The reset button size in the center (bottom) panel
     * 
     * @since v1.02
     */
    public static final Dimension RESET_BUTTON_SIZE = new Dimension(100, 50);

    /**
     * The font of the north panel
     * 
     * @since v1.02
     */
    public static final Font NORTH_PANEL_FONT = new Font(Font.MONOSPACED, Font.PLAIN, 20);

    /**
     * The initial index of a string
     * 
     * @since v1.03
     */
    public static final int INITIAL_STRING_INDEX = 0;

}