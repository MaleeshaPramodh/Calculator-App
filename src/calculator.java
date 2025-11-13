

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;




public class calculator implements ActionListener{

    JFrame frame;
    JMenuItem item1, item2;
    JMenu jm1, jm2, jm3;
    JMenuBar jmenubar1;
    JTextField textfield;
    JButton[] numButtons = new JButton[10];
    JButton[] functionButtons = new JButton[11];
    JButton addButton, subButton, mulButton, divButton, perButton, squButton;
    JButton decButton, equButton, delButton, clrButton, negButton;
    JPanel panel;
    
    Font myFont = new Font("Century Gothic", Font.BOLD, 20);
    
    double num1=0, num2=0, result=0;
    char operator;
    
    calculator() {
        frame = new JFrame("Calculator");
        
        jmenubar1 = new JMenuBar();
        jm1 = new JMenu("View");
        jm2 = new JMenu("Edit");
        jm3 = new JMenu("Help");
        
        item1 = new JMenuItem("View Help F1");
        item2 = new JMenuItem("About Calculator");
        
        jm3.add(item1);
        jm3.add(item2);
        
        jmenubar1.add(jm1);
        jmenubar1.add(jm2);
        jmenubar1.add(jm3);
        frame.setJMenuBar(jmenubar1);
        
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(470, 550);
        frame.setLayout(null);
        frame.setFont(new Font("ComicSans", Font.BOLD,20) );
        frame.setBackground(Color.gray);
        frame.setResizable(false);
        
        textfield = new JTextField();
        textfield.setBounds(50, 25, 350, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false);
        
       JButton mcButton = new JButton("MC");
       JButton mrButton = new JButton("MR");
       JButton msButton = new JButton("MS");
       JButton m1Button = new JButton("M+");
       JButton m2Button = new JButton("M-");
       JButton s1Button = new JButton("<-");
       JButton s2Button = new JButton("＜");
       JButton s3Button = new JButton("＞");
       JButton aButton = new JButton("+/-");
       JButton xButton = new JButton("1/x");
       JButton bButton = new JButton("00");
       JButton cButton = new JButton("_");
        addButton = new JButton("+");
        squButton = new JButton("√");
        subButton = new JButton("-");
        mulButton = new JButton("x");
        divButton = new JButton("/");
        decButton = new JButton(".");
        perButton = new JButton("%");
        equButton = new JButton("=");
        delButton = new JButton("DE");
        clrButton = new JButton("CL");
        negButton = new JButton("(-)");
        
        functionButtons[0]= addButton;
        functionButtons[1]= subButton;
        functionButtons[2]= mulButton;
        functionButtons[3]= divButton;
        functionButtons[4]= decButton;
        functionButtons[5]= perButton;
        functionButtons[6]= squButton;
        functionButtons[7]= equButton;
        functionButtons[8]= delButton;
        functionButtons[9]= clrButton;
        functionButtons[10]= negButton;
        
        for(int i = 0; i<11; i++){
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
            
        }
        for(int i = 0; i<10; i++){
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].addActionListener(this);
            numButtons[i].setFont(myFont);
            numButtons[i].setFocusable(false);
            
        }
        
        negButton.setBounds(50, 430, 100, 50);
        delButton.setBounds(150, 430, 100, 50);
        clrButton.setBounds(250, 430, 100, 50);
       
        panel = new JPanel();
        panel.setBounds(50, 100, 350, 300);
        panel.setLayout(new GridLayout(6, 6));
        
        panel.add(mcButton);
        panel.add(mrButton);
        panel.add(msButton);
        panel.add(m1Button);
        panel.add(m2Button);
        panel.add(s1Button);
        panel.add(s2Button);
        panel.add(s3Button);
        panel.add(aButton);
        panel.add(squButton);
        panel.add(numButtons[7]);
        panel.add(numButtons[8]);
        panel.add(numButtons[9]);
        panel.add(divButton);
        panel.add(perButton);
        panel.add(numButtons[4]);
        panel.add(numButtons[5]);
        panel.add(numButtons[6]);
        panel.add(mulButton);
        panel.add(xButton);
        panel.add(numButtons[1]);
        panel.add(numButtons[2]);
        panel.add(numButtons[3]);
        panel.add(subButton);
        panel.add(cButton); 
        panel.add(numButtons[0]);
        panel.add(bButton);
        panel.add(decButton);
        panel.add(addButton);
        panel.add(equButton); 
        
        
        frame.add(panel);
        frame.add(negButton);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(textfield);
        frame.setVisible(true);
    }

    
    public static void main(String[] args) {
        
        calculator calc = new calculator();
    }    

    @Override
    public void actionPerformed(ActionEvent e) {
       for(int i=0; i<10; i++){
           if(e.getSource() == numButtons[i]){
               textfield.setText(textfield.getText().concat(String.valueOf(i)));
               
           }
       }
       if(e.getSource() == decButton){
               textfield.setText(textfield.getText().concat("."));
       }
       if(e.getSource() == addButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '+';
               textfield.setText("");
       }
       if(e.getSource() == subButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '-';
               textfield.setText("");
       }
       if(e.getSource() == mulButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '*';
               textfield.setText("");
       }
       if(e.getSource() == divButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '/';
               textfield.setText("");
       }
       if(e.getSource() == perButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '%';
               textfield.setText("");
       }
       if(e.getSource() == squButton){
               num1 = Double.parseDouble(textfield.getText());
               operator = '√';
               textfield.setText("");
       }
       if(e.getSource() == equButton){
               num2 = Double.parseDouble(textfield.getText());
               switch(operator){
                   case'+':
                   result=num1+num2;
                   break;
                   case'-':
                   result=num1-num2;
                   break;
                   case'*':
                   result=num1*num2;
                   break;
                   case'/':
                   result=num1/num2;
                   break;
                   case'%':
                   result=num1%num2;
                   break;
                   case'√':
                   result=num1%num2;
                   break;
               }
               textfield.setText(String.valueOf(result));
               num1=result;
       }
       if(e.getSource() == clrButton){
               textfield.setText("");
       }
       if(e.getSource() == delButton){
               String string = textfield.getText();
               textfield.setText("");
               for(int i=0; i<string.length()-1; i++){
                   textfield.setText(textfield.getText()+string.charAt(i));
               }
       }
       if(e.getSource() == negButton){
               double temp = Double.parseDouble(textfield.getText());
               temp*=-1;
               textfield.setText(String.valueOf(temp));
               }
    
        if (e.getSource() == perButton) {
            String string = textfield.getText();
            textfield.setText("");
            int c = 5;

        }

    }
}
