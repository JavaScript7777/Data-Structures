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
 * @version v1.02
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
        setPreferredSize(Constants.FRAME_SIZE);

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
        panel.setBackground(Constants.NORTH_PANEL_COLOR);
        panel.setPreferredSize(Constants.HALF_FRAME_SIZE);

            // Label for input1
        JLabel input1Label = new JLabel(Constants.INPUT1_LABEL_TEXT);
        input1Label.setFont(Constants.NORTH_PANEL_FONT);;
        panel.add(input1Label);

            // Input first number
        input1 = new JTextField(Constants.INITIAL_INPUT1_FIELD_TEXT);
        input1.setEditable(Constants.EDITABLE_INPUT);
        input1.setFont(Constants.NORTH_PANEL_FONT);
        panel.add(input1);

            // Label for input1
        JLabel input2Label = new JLabel(Constants.INPUT2_LABEL_TEXT);
        input2Label.setFont(Constants.NORTH_PANEL_FONT);
        panel.add(input2Label);

            // Input first number
        input2 = new JTextField(Constants.INITIAL_INPUT2_FIELD_TEXT);
        input2.setEditable(Constants.EDITABLE_INPUT);
        panel.add(input2);
        input2.setFont(Constants.NORTH_PANEL_FONT);

            // Label for input1
        JLabel outputLabel = new JLabel(Constants.OUTPUT_LABEL_TEXT);
        outputLabel.setFont(Constants.NORTH_PANEL_FONT);
        panel.add(outputLabel);

            // Output for answer
        output = new JTextField(Constants.INITIAL_OUTPUT_FIELD_TEXT);
        output.setEditable(Constants.EDITABLE_OUTPUT);
        output.setFont(Constants.NORTH_PANEL_FONT);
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
        panel.setBackground(Constants.CENTER_PANEL_COLOR);
        panel.setPreferredSize(Constants.HALF_FRAME_SIZE);

            // Addition function button
        JButton additionButton = new JButton(Constants.ADDITION_BUTTON_LABEL);
        additionButton.addActionListener(this::addNumbers);
        additionButton.setPreferredSize(Constants.FUNCTION_BUTTON_SIZE);
        panel.add(additionButton);

            // Subtraction function button
        JButton subtractionButton = new JButton(Constants.SUBTRACTION_BUTTON_LABEL);
        subtractionButton.addActionListener(this::subtractNumbers);
        subtractionButton.setPreferredSize(Constants.FUNCTION_BUTTON_SIZE);
        panel.add(subtractionButton);

            // Multiplication function button
        JButton multiplicationButton = new JButton(Constants.MULTIPLICATION_BUTTON_LABEL);
        multiplicationButton.addActionListener(this::multiplyNumbers);
        multiplicationButton.setPreferredSize(Constants.FUNCTION_BUTTON_SIZE);
        panel.add(multiplicationButton);

            // Division function button
        JButton divisionButton = new JButton(Constants.DIVISION_BUTTON_LABEL);
        divisionButton.addActionListener(this::divideNumbers);
        divisionButton.setPreferredSize(Constants.FUNCTION_BUTTON_SIZE);
        panel.add(divisionButton);

            // Modulus function button
        JButton modulusButton = new JButton(Constants.MODULUS_BUTTON_LABEL);
        modulusButton.addActionListener(this::moduloNumbers);
        modulusButton.setPreferredSize(Constants.FUNCTION_BUTTON_SIZE);
        panel.add(modulusButton);

            // Reset function buttton
        JButton resetButton = new JButton(Constants.RESET_BUTTON_LABEL);
        resetButton.addActionListener(this::resetNumbers);
        resetButton.setPreferredSize(Constants.RESET_BUTTON_SIZE);
        panel.add(resetButton);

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
            String answer = String.valueOf(input1 + input2);
            int numberOfDigits = Math.min(answer.length(), Constants.INITIAL_OUTPUT_FIELD_TEXT.length());
            output.setText(answer.substring(Constants.INITIAL_STRING_INDEX, numberOfDigits));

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
            String answer = String.valueOf(input1 - input2);
            int numberOfDigits = Math.min(answer.length(), Constants.INITIAL_OUTPUT_FIELD_TEXT.length());
            output.setText(answer.substring(Constants.INITIAL_STRING_INDEX, numberOfDigits));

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
            String answer = String.valueOf(input1 * input2);
            int numberOfDigits = Math.min(answer.length(), Constants.INITIAL_OUTPUT_FIELD_TEXT.length());
            output.setText(answer.substring(Constants.INITIAL_STRING_INDEX, numberOfDigits));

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
            String answer = String.valueOf(input1 / input2);
            int numberOfDigits = Math.min(answer.length(), Constants.INITIAL_OUTPUT_FIELD_TEXT.length());
            output.setText(answer.substring(Constants.INITIAL_STRING_INDEX, numberOfDigits));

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
            String answer = String.valueOf(input1 % input2);
            int numberOfDigits = Math.min(answer.length(), Constants.INITIAL_OUTPUT_FIELD_TEXT.length());
            output.setText(answer.substring(Constants.INITIAL_STRING_INDEX, numberOfDigits));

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
        input1.setText(Constants.INITIAL_INPUT1_FIELD_TEXT);
        input2.setText(Constants.INITIAL_INPUT2_FIELD_TEXT);
        output.setText(Constants.INITIAL_OUTPUT_FIELD_TEXT);

    }

}