import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

public class LightButton extends JButton
{
   private static final int MAXSIZE = 50;
   private int row = 0;
   private int col = 0;
   
   public LightButton(int r, int c)
   {
      
   }
   
   //returns the row number
   public int getRow()
   {
   //temporary return statement to allow compile.
      return 0;
   }
   
   //returns the column number
   public int getCol()
   {
   //temporary return statement to allow compile.
      return 0;
   }
   
   //   turns the background color to red
   public void turnOn()
   {
      
   }
   
//   turns the background color to black
   public void turnOff()
   {
      
   }
   
   //returns true/false if the light is lit or not
   public boolean isLit()
   {
      Color color = getBackground();
      return color.equals(Color.RED);
   }
   
   //toggles a light on or off depending on if is is lit or not
   public void toggle()
   {
      
   }
}//end of LightButton