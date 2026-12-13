import java.awt.*;
import java.awt.event.*;

public class S2Q14 extends Frame implements ActionListener {
    Label lblNum1, lblNum2, lblResult;
    TextField tfNum1, tfNum2, tfResult;
    Button btnAdd, btnSub, btnMul, btnDiv;

    S2Q14() {
        setLayout(new GridLayout(5, 2, 10, 10));

        lblNum1   = new Label("Number 1:");
        lblNum2   = new Label("Number 2:");
        lblResult = new Label("Result:");
        tfNum1    = new TextField(10);
        tfNum2    = new TextField(10);
        tfResult  = new TextField(10);
        tfResult.setEditable(false);          // user can't type in the result box

        btnAdd = new Button("Addition");
        btnSub = new Button("Subtraction");
        btnMul = new Button("Multiplication");
        btnDiv = new Button("Division");

        add(lblNum1);   
        add(tfNum1);
        add(lblNum2);   
        add(tfNum2);
        add(btnAdd);    
        add(btnSub);
        add(btnMul);    
        add(btnDiv);
        add(lblResult); 
        add(tfResult);

        btnAdd.addActionListener(this);
        btnSub.addActionListener(this);
        btnMul.addActionListener(this);
        btnDiv.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("Calculator");
        setSize(350, 300);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(tfNum1.getText());
            double b = Double.parseDouble(tfNum2.getText());
            double result = 0;

            if (e.getSource() == btnAdd) {
                result=a+b;
            }
            else if (e.getSource() == btnSub) {
                result = a - b;
            }
            else if (e.getSource() == btnMul) {
                result = a * b;
            }
            else {
                if (b == 0) {
                    tfResult.setText("Cannot divide by 0");
                    return;    
                }
                result = a / b;
            }
            tfResult.setText("" + result);
        } 
        catch (NumberFormatException ex) {
            tfResult.setText("Invalid input");
        }
    }

    public static void main(String[] args) {
        new S2Q14();
    }
}