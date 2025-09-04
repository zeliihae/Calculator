
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;


public class Calculator {
     int boardwidth=360;
     int boardheight=540;

      Color customLightGray=new Color(212,212,210);
     Color customOrange=new Color(255,149,0);
        Color customDarkGray=new Color(80,80,80);
        Color customBlack=new Color(28,28,28);

        String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

     JFrame frame=new JFrame("Calculator");
     JPanel displayPanel=new JPanel();
     JLabel displayLabel=new JLabel();
     JPanel buttonsPanel=new JPanel();

     String A="0";
     String operator=null;
     String B=null;
    public Calculator() {
       
        frame.setSize(boardwidth, boardheight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel,BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for(int i=0;i<=buttonValues.length;i++){
            String buttonValue = buttonValues[i];
            JButton button=new JButton();
            button.setFont(new Font("Arial", Font.PLAIN, 30));
           button.setText(buttonValue);
           button.setFocusPainted(false);
           button.setBorder(new LineBorder(customBlack));
           
            if(Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else if(Arrays .asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(Color.black);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
             buttonsPanel.add(button);


             button.addActionListener(new ActionListener() {
                
                 @Override
                 public void actionPerformed(ActionEvent e) {
                   String buttonvalue=button.getText();
                   if(Arrays.asList(topSymbols).contains(buttonvalue)){
if(buttonvalue=="AC"){
    clearall();
    displayLabel.setText("0");

                   }
                   else if(buttonvalue=="+/-"){
                    double numdisplay=Double.parseDouble(displayLabel.getText());
                    numdisplay*=-1;
                    displayLabel.setText(removezero(numdisplay));

                   }
                   else if(buttonvalue=="%"){
                     double numdisplay=Double.parseDouble(displayLabel.getText());
                    numdisplay/=100;
                    displayLabel.setText(removezero(numdisplay));

                   }
                   }
                   else if(Arrays.asList(rightSymbols).contains(buttonvalue)){
                    if(buttonvalue=="="){
                        if(A!=null){
                            B=displayLabel.getText();
                           double NumA=Double.parseDouble(A);
                            double NumB=Double.parseDouble(B);

                            if(operator=="+"){
                                displayLabel.setText(removezero(NumA+NumB));
                            }
                            else if(operator=="-"){
                                displayLabel.setText(removezero(NumA-NumB));
                            }
                            else if(operator=="×"){
                                displayLabel.setText(removezero(NumA*NumB));
                            }
                            else if(operator=="÷"){
                                displayLabel.setText(removezero(NumA/NumB));
                            }
                            clearall();
                        }
                    }
                    else  if("+÷×-".contains(buttonvalue)){
                        if(operator==null){
                            A=displayLabel.getText();
                            operator=buttonvalue;
                           B="0";
                        }
                        displayLabel.setText("0");

                    }
                      
                   }
                   else{
                      if("0123456789".contains(buttonvalue)){
                        if(displayLabel.getText().equals("0")){
                            displayLabel.setText(buttonvalue);
                        }
                        else{
                            displayLabel.setText(displayLabel.getText()+buttonvalue);
                        }
                      }
                      else if(buttonvalue==".") { 
                          if(!displayLabel.getText().contains(".")){
                              displayLabel.setText(displayLabel.getText()+buttonvalue);
                          }
                      }
                   }

                 }
             });
              frame.setVisible(true);

        }

    }

    public void clearall() {
        A = "0";
        operator = null;
        B = null;
    
    }
    String removezero(double numdisplay){
        if(numdisplay%1==0)
       return Integer.toString((int)numdisplay);
       else
       return Double.toString(numdisplay);
    }


}
