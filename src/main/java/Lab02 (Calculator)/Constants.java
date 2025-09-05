import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Point;

/**
 * Holds universal constants used by either Calculator
 * or CalculatorDriver
 * 
 * @author  JavaScript7777
 * @version v1.00 - untested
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

    /**
     * Vertical gap between border layout sections
     */
    public static final int VERTICAL_GAP = 0;

    /**
     * Horizontal gap between border layout sections
     */
    public static final int HORIZONTAL_GAP = 0;

    /**
     * Editablility for input text fields
     */
    public static final boolean EDITABLE_INPUT = true;

    /**
     * Label text for Input 1
     */
    public static final String INPUT1_LABEL_TEXT = "Input 1:";

    /**
     * Input 1 text field initial text
     */
    public static final String INITIAL_INPUT1_FIELD_TEXT = "1234";

    /**
     * Label text for input 2 text label
     */
    public static final String INPUT2_LABEL_TEXT = "Input 2:";

    /**
     * Input 2 text field initial text
     */
    public static final String INITIAL_INPUT2_FIELD_TEXT = "5678";
    
    /**
     * Editability for output text fields
     */
    public static final boolean EDITABLE_OUTPUT = false;

    /**
     * Text field for output label
     */
    public static final String OUTPUT_LABEL_TEXT = "Answer:";

    /**
     * Initial text for output text field
     */
    public static final String INITIAL_OUTPUT_FIELD_TEXT = "0000";

    /**
     * Label text for the addition button
     */
    public static final String ADDITION_BUTTON_LABEL = "+";

    /**
     * Label text for the subtraction button
     */
    public static final String SUBTRACTION_BUTTON_LABEL = "-";

    /**
     * Label text for the multiplication button
     */
    public static final String MULTIPLICATION_BUTTON_LABEL = "x";

    /**
     * Label text for the division button
     */
    public static final String DIVISION_BUTTON_LABEL = "/";

    /**
     * Label text for the modulus button
     */
    public static final String MODULUS_BUTTON_LABEL = "%";\

    /**
     * Label text for the reset button
     */
    public static final String RESET_BUTTON_LABEL = "Reset";

}