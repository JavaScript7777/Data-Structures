//NAME
//Honor Code Statement

import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.awt.event.*;

/**
 * This creatw
 */
public class GuessMyColor extends JFrame
{
   //declare components for the GuessMyColor game
   private JPanel samplePanel = new JPanel();
   private JPanel targetPanel = new JPanel();
   private JLabel titleLabel = new JLabel();
   private int targetRed = 0;
   private int targetGreen = 0;
   private int targetBlue = 0;
   private int red = 0;
   private int green = 0;
   private int blue= 0;
   
   //constructor method that runs when the game is first begun.
   public GuessMyColor()
   {
      initGUI();//initializes all of the components and adds them to the JFrame.
      setTitle("Guess My Color");       
      pack(); // defined in Window class in Java and it sizes the frame so that all its contents are at or above their preferred sizes.
      setLocationRelativeTo(null);
      setVisible(true);
      setDefaultCloseOperation(EXIT_ON_CLOSE);
      generateTargetColor();//will generate a random color for the user to try to match.
   }//end of constructor
   
   //method that will initialize components and add them to the JFrame
   //create the labels, buttons, target panel, sample panel, and add event Listeners.
   private void initGUI()
   {
      /*
      Enter your code here to complete this method
      */
   }

   
   private void updateColorSample()
   {
       /*
      Enter your code here to complete this method
      */
      
      //you may uncomment these lines below to be able to accurately test your game.
      // System.out.println(red+", "+green+", "+blue);
      // System.out.println(targetRed+", "+targetGreen+", "+targetBlue);
   }//end of updateColorSample
   
   private void generateTargetColor()
   {
      /*
      Enter your code here to complete this method
      */
   }//end of generateTargetColor
   
         
   private class MoreRedListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of MoreRedListener
   
   private class LessRedListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of LessRedListener
   
   private class MoreGreenListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of MoreGreenListener
   
   private class LessGreenListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of LessGreenListener
   
   private class MoreBlueListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of MoreBlueListener
   
   private class LessBlueListener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)
      {
      /*
      Enter your code here to complete this method
      */
      }
   }//end of LessBlueListener
   
   public static void main(String[] arg)
   {
      EventQueue.invokeLater(
         new Runnable() {
            public void run() 
            {
               new GuessMyColor();
            }
         });  
   }//end of main
}//end of class