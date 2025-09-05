import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

/**
 * The main JPanel, holding all parts of the calcultor itself
 * <p>
 * <pre>
 *     The Upper Subpanel:
 *         This panel holds the number inputs and the output
 *     The Inner Subpanel:
 *         This panel holds the operations for the calculator
 * </pre>
 * 
 * @author  JavaScript7777
 * @version v0.03 - partially tested
 * @see     Constants
 * @since   v0.01 - untested
 */
public class Calculator extends JPanel {

    /**
     * This panel holds the input and output text field
     * 
     * @since v0.01 - untested
     */
    private JPanel northPanel;

    /**
     * This panel holds the operation buttons
     * 
     * @since v0.01 - untested
     */
    private JPanel centerPanel;

    /**
     * The text field for the first input
     * 
     * @since v0.02 - untested
     */
    private JTextField input1;

    /**
     * The text field for the second input
     * 
     * @since v0.02 - untested
     */
    private JTextField input2;

    /**
     * The text field for the answer
     * 
     * @since v0.02 - untested
     */
    private JTextField output;

    /**
     * Primary constructor for the calculator, initializes both
     * the input fields, the output field and the function buttons
     * 
     * @since v0.01 - untested
     */
    public Calculator() {

            // Set up the Jpanel
        setBounds(Constants.CONTENT_PANE_AREA);
        setLayout(new BorderLayout(0, 0));

            // Creates the north (top) panel with the input/outputs
        northPanel = getInitialNorthPanel();
        add(northPanel, BorderLayout.NORTH);

        //     // Creates the center (bottom) panel with the functions
        // centerPanel = getInitialNorthPanel();
        // add(centerPanel, BorderLayout.CENTER);

    }

    /**
     * Returns the north panel with input and output labels and text fields
     * 
     * @return the original north panel
     */
    private JPanel getInitialNorthPanel() {

            // initialize panel
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

            // Label for input1
        JLabel input1Label = new JLabel("Input 1:");
        panel.add(input1Label, FlowLayout.LEFT);

            // Input first number
        input1 = new JTextField("1234");
        input1.setEditable(true);
        panel.add(input1, FlowLayout.LEFT);

            // Label for input1
        JLabel input2Label = new JLabel("Input 2:");
        panel.add(input2Label, FlowLayout.LEFT);

            // Input first number
        input2 = new JTextField("5678");
        input2.setEditable(true);
        panel.add(input2, FlowLayout.LEFT);

            // Label for input1
        JLabel outputLabel = new JLabel("Answer:");
        panel.add(outputLabel, FlowLayout.LEFT);

            // Output for answer
        output = new JTextField("0000");
        panel.add(output, FlowLayout.LEFT);

            // return the generated panel
        return panel;
    }

}