import java.awt.*;
import java.awt.event.*;

public class S1Q27 extends Frame implements ActionListener{
    Button btnRed, btnBlue, btnPink;
    S1Q27(){
        setLayout(new FlowLayout());

        btnRed=new Button("Red");
        btnBlue=new Button("Blue");
        btnPink=new Button("Pink");

        add(btnRed);
        add(btnBlue);
        add(btnPink);

        btnRed.addActionListener(this);
        btnBlue.addActionListener(this);
        btnPink.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("Red or Blue or Pink");
        setSize(400,500);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==btnRed){
            setBackground(Color.RED);
        }
        else if(e.getSource()==btnPink){
            setBackground(Color.PINK);
        }
        else{
            setBackground(Color.BLUE);
        }
    }
    public static void main(String args[]){
        new S1Q27();
    }
}