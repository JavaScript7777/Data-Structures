import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

public class Framed extends JFrame
{
   private static final int GRIDSIZE = 3;
   private LightButton[][] lightButton = new LightButton[GRIDSIZE][GRIDSIZE];

   public Framed()
   {
      initGUI();
      setTitle("Framed");
      setResizable(false);
      pack();
      setLocationRelativeTo(null);
      setVisible(true);
      setDefaultCloseOperation(EXIT_ON_CLOSE);
      newGame();
   }//end of constructor
   
   public void initGUI()
   {  
      TitleLabel titleLabel = new TitleLabel("Framed");
      add(titleLabel, BorderLayout.NORTH);
      
      
      
      
   }//end of initGUI
   
   public class ToggleListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
         LightButton button = (LightButton) e.getSource();
        
         
         //check to see if game is over
         
      }
   }//end of ToggleListener
   
   private void endGameIfDone()
   {
      boolean done = false;/*temporary value use the Light Button isLit() to check each light has the 
      correct isLit() value*/
      
      
      if(done)
      {
         String message = "Congrats! You Won! Do you want to play again?";
         int option = JOptionPane.showConfirmDialog(this, message, "Play Again?", JOptionPane.YES_NO_OPTION);
         if(option == JOptionPane.YES_OPTION)
            newGame();
         else
            System.exit(0);
      }
   }
   
   private void newGame()
   {
      //turns all lights on, then the middle light off
      
      
      //generate a random game setup
    
   }//end of new game
   
   private void toggleLights(int row, int col)
   {
      
       //Corners
            
       //middles
   }
   
   public static void main(String[] arg)
   {
      try{
         String className = UIManager.getCrossPlatformLookAndFeelClassName();
         UIManager.setLookAndFeel(className);
      }
      catch (Exception e) {}
      
      EventQueue.invokeLater(
         new Runnable() {
            public void run() 
            {
               new Framed();
            }
         });  
   }//end of main

}//end of Framed