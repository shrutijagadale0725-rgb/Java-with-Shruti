import java.awt.*;
import java.awt.event.*;

public class S2Q7 extends Frame implements MouseListener, KeyListener{

    Label lblMouse, lblKey;
    S2Q7(){
        setLayout(new FlowLayout());

        lblMouse=new Label("Mouse action: none                   ");
        lblKey=new Label("Key typed: none                        ");

        add(lblMouse);
        add(lblKey);

        addMouseListener(this);
        addKeyListener(this);

        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });


        setTitle("Mouse and Key");
        setSize(350,200);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e){
        lblMouse.setText("Mouse action:Clicked");
    }
    public void mouseEntered(MouseEvent e){
        lblMouse.setText("Mouse Action:Entered");
    }
    public void mouseExited(MouseEvent e){ 
        lblMouse.setText("Mouse Action:Exited");
    }
    public void mousePressed(MouseEvent e){ }
    public void mouseReleased(MouseEvent e){ }


    public void keyTyped(KeyEvent e){
        lblKey.setText("Key typed:"+e.getKeyChar());
    }
    public void keyPressed(KeyEvent e){ } 
    public void keyReleased(KeyEvent e){ }

    public static void main(String args[]){
        new S2Q7();
    }
}