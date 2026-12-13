import java.awt.*;
import java.awt.event.*;

class OddEven extends Frame implements ActionListener{

    Label lblEnter, lblResult;
    Button btnCheck;
    TextField tfNum;

    OddEven(){
            setLayout(new FlowLayout());

            lblEnter = new Label("Enter a number:");
            tfNum= new TextField(10);
            btnCheck = new Button("Check");
            lblResult = new Label("                 ");

            add(lblEnter);
            add(tfNum);
            add(btnCheck);
            add(lblResult);

            btnCheck.addActionListener(this);

            addWindowListener(new WindowAdapter(){
                public void windowClosing(WindowEvent e){
                    System.exit(0);
                }
            });

            setTitle("Even or Odd");
            setSize(350,300);
            setVisible(true);
        }

        public void actionPerformed(ActionEvent e){
            try{
                int n=Integer.parseInt(tfNum.getText());
                if(n%2==0){
                    lblResult.setText(n+" is even");
                }
                else{
                    lblResult.setText(n+" is odd");
                }
            }   
            catch(NumberFormatException ex){
                lblResult.setText("Please enter valid number");
            }
        }

        public static void main(String args[]){
            new OddEven();
        }
}