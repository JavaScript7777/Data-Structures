import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;

/**
 * Class to display the title of the game
 * 
 * @author  unknown
 * @version v1.00
 * @see     Framed
 */
public class TitleLabel extends JLabel
{

   /**
    * Sole constuctor of the class. Constructs a label with
    * white text and a black background;
    * 
    * @param title the title of the game to make this label
    * @since       1.00
    */
   public TitleLabel(String title)
   {

         // initialize the class
      Font font = new Font("Serif", Font.BOLD, 32);
      setFont(font);
      setBackground(Color.BLACK);
      setForeground(Color.WHITE);
      setOpaque(true);
      setHorizontalAlignment(JLabel.CENTER);
      setText(title);

   }

}