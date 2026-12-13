import java.awt.*;
import java.awt.event.*;

public class BorderDemo extends Frame implements ActionListener{
    Button btnNorth, btnSouth, btnEast, btnWest, btnCenter;

    BorderDemo(){
        setLayout(new FlowLayout());

        btnNorth=new Button("North");
        btnSouth=new Button("South");
        btnEast=new Button("East");
        btnWest=new Button("West");
        btnCenter=new Button("Center");
        
        add(btnNorth, BorderLayout.NORTH);
        add(btnSouth, BorderLayout.SOUTH);
        add(btnEast, BorderLayout.EAST);
        add(btnWest, BorderLayout.WEST);
        add(btnCenter, BorderLayout.CENTER);

        btnNorth.addActionListener(this);
        btnSouth.addActionListener(this);
        btnEast.addActionListener(this);
        btnWest.addActionListener(this);
        btnCenter.addActionListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });

        setTitle("BorderLayout Demo");
        setSize(400,300);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
     
        setTitle(e.getActionCommand());
    }
    public static void main(String args[]){
        new BorderDemo();
    }
}