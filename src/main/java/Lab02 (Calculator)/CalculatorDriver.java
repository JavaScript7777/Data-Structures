import javax.swing.JFrame;

/**
 * Creates a frame with a 5 function calculator, displaying
 * 2 input textboxes, 1 output textbox, and +, -, x, /, and
 * % (modulus) function buttons
 * 
 * @author  JavaScript7777
 * @version v1.01 - untested
 * @see     Constants
 * @see     Calculator
 * @since   v0.01 - untested
 */
public class CalculatorDriver {

    /**
     * main method, launches the window
     * 
     * @param args required; does not effect the output
     * @since      v0.01 - untested
     */
    public static void main(String[] args) {
        
            // Create and display the window
        JFrame frame = new JFrame(Constants.FRAME_TITLE);
        frame.setContentPane(new Calculator());
        frame.getContentPane().setPreferredSize(Constants.FRAME_SIZE);
        frame.pack();
        frame.setLocation(Constants.FRAME_LOCATION);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(Constants.FRAME_RESIZABLITY);
        frame.setVisible(Constants.FRAME_VISIBILITY);

    }

}