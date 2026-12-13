import java.awt.*; //gives frame,label,button,textfield
import java.awt.event.*; //Action listener, actionevent

public class EvenOdd extends Frame implements ActionListener{
    //extends Frame means our class is the window
    //implements ActionListener means our class promises to handle button clicks.

    Label lblEnter, lblResult;
    TextField tfNum;
    Button btnCheck;
    //class level variable : Should be decalred outside the constructor

    EvenOdd(){
        setLayout(new FlowLayout());

        lblEnter = new Label("Enter a number:");
        tfNum = new TextField(10);
        btnCheck = new Button("Check");
        lblResult = new Label("                          ");

        add(lblEnter);
        add(tfNum);
        add(btnCheck);
        add(lblResult);

        btnCheck.addActionListener(this); //conncet button to the code
        
        //make the window closeable
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("Even or Odd");
        setSize(350, 150);
        setVisible(true);
    } 

    public void actionPerformed(ActionEvent e){
        try{
            int n=Integer.parseInt(tfNum.getText());
            if(n%2==0){
                lblResult.setText(n+" is Even");
            }
            else{
                lblResult.setText(n+" is Odd");
            }
        }
        catch(NumberFormatException ex){
                lblResult.setText("Please enter a valid number:");
            }
        }

        public static void main(String args[]){
            new EvenOdd();
        }

}

