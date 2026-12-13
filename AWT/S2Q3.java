import java.awt.*;
import java.awt.event.*;

public class S2Q3 extends Frame implements ActionListener {
    List listSubjects;
    Button btnShow;
    TextArea taResult;

    S2Q3(){
            setLayout(new FlowLayout());

            listSubjects=new List(5, true);
            listSubjects.add("Java");
            listSubjects.add("Python");
            listSubjects.add("DBMS");
            listSubjects.add("Networking");
            listSubjects.add("Operating System");

            btnShow=new Button("Show");
            taResult=new TextArea(6,25);

            add(listSubjects);
            add(btnShow);
            add(taResult);
            
            btnShow.addActionListener(this);
            addWindowListener(new WindowAdapter(){
                public void windowClosing(WindowEvent e){
                    System.exit(0);
                }
            });

            setTitle("Subjects");
            setSize(300, 350);
            setVisible(true);
        }
    @Override
    public void actionPerformed(ActionEvent e) {

        taResult.setText("");
        String[] selected=listSubjects.getSelectedItems();
        for(String s: selected){
            taResult.append(s+"\n");
        }
    }
    public static void main(String args[]){
        new S2Q3();
    }
}