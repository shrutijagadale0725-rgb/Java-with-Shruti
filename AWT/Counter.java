import java.awt.*;
import java.awt.event.*;

public class Counter extends Frame implements ActionListener {
    Label lblCount;
    Button btnInc, btnDec, btnReset;
    int count = 0;

    Counter(){
        setLayout(new FlowLayout());

        lblCount=new Label("0       ");
        btnInc=new Button("Increment");
        btnDec=new Button("Decrement");
        btnReset=new Button("Reset");

        add(lblCount);
        add(btnInc);
        add(btnDec);
        add(btnReset);

        btnInc.addActionListener(this);
        btnDec.addActionListener(this);
        btnReset.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("Counter");
        setSize(300,150);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==btnInc){
            count++;
        }
        else if(e.getSource()==btnDec){
            count--;
        }
        else{
            count=0;
        }
        lblCount.setText(" "+count);
    }    
    public static void main(String args[]){
        new Counter();
    }
}