
import java.awt.*;
import java.awt.event.*;

public class S2Q28 extends Frame implements ActionListener {

    Label lblName, lblGender, lblHobbies, lblCourse;
    TextField tfName;

    CheckboxGroup cbgGender;
    Checkbox rbMale, rbFemale;

    Checkbox cbReading, cbMusic, cbSports;

    Choice chCourse;
    Button btnSubmit;
    TextArea taResult;

    S2Q28() {

        setLayout(new FlowLayout());

        lblName = new Label("Name:");
        tfName = new TextField(20);

        lblGender = new Label("Gender:");

        cbgGender = new CheckboxGroup();

        rbMale = new Checkbox("Male", cbgGender, false);
        rbFemale = new Checkbox("Female", cbgGender, false);

        lblHobbies = new Label("Hobbies:");

        cbReading = new Checkbox("Reading");
        cbMusic = new Checkbox("Music");
        cbSports = new Checkbox("Sports");

        lblCourse = new Label("Course:");

        chCourse = new Choice();
        chCourse.add("MCA");
        chCourse.add("BCA");
        chCourse.add("MBA");

        btnSubmit = new Button("Submit");

        taResult = new TextArea(8, 30);

        add(lblName);
        add(tfName);

        add(lblGender);
        add(rbMale);
        add(rbFemale);

        add(lblHobbies);
        add(cbReading);
        add(cbMusic);
        add(cbSports);

        add(lblCourse);
        add(chCourse);

        add(btnSubmit);
        add(taResult);

        btnSubmit.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setTitle("Registration Form");
        setSize(400, 450);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = tfName.getText();

        String gender = "Not selected";

        Checkbox selected = cbgGender.getSelectedCheckbox();

        if (selected != null) {
            gender = selected.getLabel();
        }

        String hobbies = "";

        if (cbReading.getState())
            hobbies += "Reading ";

        if (cbMusic.getState())
            hobbies += "Music ";

        if (cbSports.getState())
            hobbies += "Sports ";

        if (hobbies.equals(""))
            hobbies = "None";

        String course = chCourse.getSelectedItem();

        taResult.setText(
            "Name: " + name + "\n" +
            "Gender: " + gender + "\n" +
            "Hobbies: " + hobbies + "\n" +
            "Course: " + course
        );
    }

    public static void main(String[] args) {
        new S2Q28();
    }
}
