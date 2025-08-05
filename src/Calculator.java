import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator implements ActionListener {
JFrame frame;JTextField textField;
JButton[] numButtons=new JButton[10];
JButton[] functiButtons=new JButton[9];
JButton addButton,subbButton,mulbButton,divideButton;
JButton decButton,eqButton,clrButton,delButton;
JButton negButton;
JPanel panel;
Font myFont=new Font("ink free",Font.BOLD,30);
double num1=0,num2=0,result=0;
char opreator;
    Calculator(){
        frame=new JFrame("MY CALCULATOR");
        frame.setDefaultCloseOperation(frame.EXIT_ON_CLOSE);
        frame.setSize(420,520);
        frame.setVisible(true);
        frame.setLayout(null);
        textField=new JTextField();
        textField.setBounds(50,25,300,50);
        textField.setFont(myFont);
        addButton=new JButton("+");
        subbButton=new JButton("-");
        mulbButton=new JButton("*");
        divideButton=new JButton("/");
        decButton=new JButton("Dc");
        clrButton=new JButton("CLR");
        eqButton=new JButton("=");
        delButton=new JButton("Dlt");
        negButton=new JButton("-ve");
        functiButtons[0]= addButton;
        functiButtons[1]=subbButton;
        functiButtons[2]=mulbButton;
        functiButtons[3]=divideButton;
        functiButtons[4]=decButton;
        functiButtons[5]=clrButton;
        functiButtons[6]=eqButton;
        functiButtons[7]=delButton;
        functiButtons[8]=negButton;
        for(int i=0;i<=8;i++){
            functiButtons[i].addActionListener(this);
            functiButtons[i].setFont(myFont);
            functiButtons[i].setFocusable(false);
        }

        for(int i=0;i<=9;i++){
            numButtons[i] = new JButton(String.valueOf(i));
            numButtons[i].addActionListener(this);
            numButtons[i].setFont(myFont);
            numButtons[i].setFocusable(false);
        }
        negButton.setBounds(250,430,145,50);
        delButton.setBounds(50,430,145,50);
        clrButton.setBounds(150,430,145,50);
        frame.add(delButton);
        frame.add(clrButton);

        panel=new JPanel();
        panel.setBounds(50,100,300,300);
        panel.setLayout(new GridLayout(4,4,10,10));
        panel.add(numButtons[1]);
        panel.add(numButtons[2]);
        panel.add(numButtons[3]);
        panel.add(addButton);
        panel.add(numButtons[4]);
        panel.add(numButtons[5]);
       panel.add(numButtons[6]);
        panel.add(subbButton);
        panel.add(numButtons[7]);
        panel.add(numButtons[8]);
         panel.add(numButtons[9]);
       panel.add(mulbButton);
panel.add(eqButton);
panel.add(numButtons[0]);
panel.add(decButton);
panel.add(divideButton);

        
        //panel.setBackground(Color.gray);
        frame.add(negButton);
        frame.add(panel);
        frame.add(textField);
        textField.setEditable(false);
    }
    public static void main(String[] args) throws Exception {
        Calculator calc= new Calculator();
    }
    @Override
    public void actionPerformed(ActionEvent e) {
       for(int i=0;i<=9;i++){
        if(e.getSource()==numButtons[i]){
textField.setText(textField.getText().concat(String.valueOf(i)));
        }
       }
       if(e.getSource()==decButton){
        textField.setText(textField.getText().concat("."));
       }

        if(e.getSource()==addButton){
       num1=Double.parseDouble(textField.getText());
       opreator='+';
       textField.setText("");
       }

        if(e.getSource()==subbButton){
       num1=Double.parseDouble(textField.getText());
       opreator='-';
       textField.setText("");
       }

        if(e.getSource()==mulbButton){
       num1=Double.parseDouble(textField.getText());
       opreator='*';
       textField.setText("");
       }

        if(e.getSource()==divideButton){
       num1=Double.parseDouble(textField.getText());
       opreator='/';
       textField.setText("");
       }
       if(e.getSource()==eqButton){
num2=Double.parseDouble(textField.getText());
switch(opreator){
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
}
textField.setText(String.valueOf(result));
num1=result;
       }
       if(e.getSource()==clrButton){
        textField.setText("");
       }
       if (e.getSource()==delButton) {
        String string=textField.getText();
    
        if (!string.isEmpty()) {
        textField.setText(string.substring(0, string.length() - 1));
    }
 
        }
    

       if(e.getSource()==negButton){
Double temp=Double.parseDouble(textField.getText());
temp*=-1;
textField.setText(String.valueOf(temp));
       }
    
}}
