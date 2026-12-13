import java.awt.*;
import java.awt.event.*;

public class S1Q9 extends Frame implements ActionListener{
    Label lblName, lblResult;
    Button btnGreet;
    TextField tfName;

    S1Q9(){
        setLayout(new FlowLayout());

        lblName=new Label("Enter a name");
        tfName=new TextField(15);
        btnGreet=new Button("Greet");
        lblResult=new Label("                        ");

        add(lblName);
        add(tfName);
        add(btnGreet);
        add(lblResult);

        btnGreet.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("Hello App");
        setSize(400,400);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        lblResult.setText("Hello,"+tfName.getText());   
    }
    public static void main(String args[]){
        new S1Q9();
    }

}