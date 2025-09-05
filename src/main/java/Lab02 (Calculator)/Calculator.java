import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import java.awt.event.ActionEvent;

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
 * @version v0.08 - partially tested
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

            // Creates the center (bottom) panel with the functions
        centerPanel = getInitialCenterPanel();
        add(centerPanel, BorderLayout.CENTER);

    }

    /**
     * Returns the north panel with input and output labels and text fields
     * 
     * @return the original north panel
     * @since  v0.02 - untested
     */
    private JPanel getInitialNorthPanel() {

            // initialize panel
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

            // Label for input1
        JLabel input1Label = new JLabel("Input 1:");
        panel.add(input1Label);

            // Input first number
        input1 = new JTextField("1234");
        input1.setEditable(true);
        panel.add(input1);

            // Label for input1
        JLabel input2Label = new JLabel("Input 2:");
        panel.add(input2Label);

            // Input first number
        input2 = new JTextField("5678");
        input2.setEditable(true);
        panel.add(input2);

            // Label for input1
        JLabel outputLabel = new JLabel("Answer:");
        panel.add(outputLabel);

            // Output for answer
        output = new JTextField("0000");
        output.setEditable(false);
        panel.add(output);

            // return the generated panel
        return panel;
    }

    /**
     * Returns the center panel with function buttons
     * 
     * @return the original center panel
     * @since   v0.05 - untested
     */
    private JPanel getInitialCenterPanel() {

            // initialize panel
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

            // Addition function button
        JButton additionButton = new JButton("+");
        additionButton.addActionListener(this::addNumbers);
        panel.add(additionButton);

            // Subtraction function button
        JButton subtractionButton = new JButton("-");
        subtractionButton.addActionListener(this::subtractNumbers);
        panel.add(subtractionButton);

            // Multiplication function button
        JButton multiplicationButton = new JButton("x");
        multiplicationButton.addActionListener(this::multiplyNumbers);
        panel.add(multiplicationButton);

            // Division function button
        JButton divisionButton = new JButton("/");
        divisionButton.addActionListener(this::divideNumbers);
        panel.add(divisionButton);

            // Modulus function button
        JButton modulusButton = new JButton("%");
        modulusButton.addActionListener(this::moduloNumbers);
        panel.add(modulusButton);

            // Reset function buttton
        JButton resetButton = new JButton("reset");
        resetButton.addActionListener(this::resetNumbers);
        panel.add(resetButton)

            // Return the generated panel
        return panel;
    }

    /**
     * Adds the numbers in input1 and input2 and changes the output to the
     * answer of the question, if there are letters or symbols, it won't make
     * updates.
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void addNumbers(ActionEvent e) {

            // Catch exceptions thrown if there are letters
        try {
                // Add the numbers
            double input1 = Double.parseDouble(this.input1.getText());
            double input2 = Double.parseDouble(this.input2.getText());
            double answer = input1 + input2;
            output.setText(String.valueOf(answer));
        } catch (Exception ex) {
            // Do nothing if invalid input
        }
    }

    /**
     * Subtracts the number from input2 from input1 and changes the output to
     * the answer of the question, if there are letters or symbols, it won't
     * make updates.
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void subtractNumbers(ActionEvent e) {

            // Catch exceptions thrown if there are letters
        try {
                // Subtract the numbers
            double input1 = Double.parseDouble(this.input1.getText());
            double input2 = Double.parseDouble(this.input2.getText());
            double answer = input1 - input2;
            output.setText(String.valueOf(answer));
        } catch (Exception ex) {
            // Do nothing if invalid input
        }

    }

    /**
     * Multiplies the numbers in input1 and input2 and changes the output to
     * the answer of the question, if there are letters or symbols, it won't
     * make updates.
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void multiplyNumbers(ActionEvent e) {

            // Catch excpetions thrown if there are letters
        try {
                // Multiply the numbers
            double input1 = Double.parseDouble(this.input1.getText());
            double input2 = Double.parseDouble(this.input2.getText());
            double answer = input1 * input2;
            output.setText(String.valueOf(answer));
        } catch (Exception ex) {
            // Do nothing if invalid input
        }

    }

    /**
     * Divides the number from input2 from input1 and changes the output to
     * the answer of the question, if there are letters or symbols, it won't
     * make updates.
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void divideNumbers(ActionEvent e) {

            // Catch excetions thrown if there are letters
        try {
                // Divide the numbers
            double input1 = Double.parseDouble(this.input1.getText());
            double input2 = Double.parseDouble(this.input2.getText());
            double answer = input1 / input2;
            output.setText(String.valueOf(answer));
        } catch (Exception ex) {
            // Do nothing if invalid input
        }

    }

    /**
     * Makes output the answer to the modulus of input1 and input2
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void moduloNumbers(ActionEvent e) {

            // Catch exceptions thrown if there are letters
        try {
                // Modulo numbers
            double input1 = Double.parseDouble(this.input1.getText());
            double input2 = Double.parseDouble(this.input2.getText());
            double answer = input1 % input2;
            output.setText(String.valueOf(answer));
        } catch (Exception ex) {
            // Do nothing if invalid input
        }

    }

    /**
     * Resets the text fields to orginal values
     * 
     * @param e the action that occured
     * @since   v0.05 - untested
     */
    private void resetNumbers(ActionEvent e) {
        
            // Change text field text to default text
        input1.setText("1234");
        input2.setText("5678");
        output.setText("0000");

    }

}