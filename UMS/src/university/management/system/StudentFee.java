package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentFee extends JFrames implements ActionListener {

    JTextField textFieldName, textFieldRoll, textFieldAmount, textFieldPaid, textFieldDue;
    JComboBox comboBoxCourse, comboBoxBranch;
    JButton submit, cancel;

    StudentFee() {
        setSize(900, 700);
        setLocation(300, 50);

        JLabel heading = new JLabel("Student Fee Details");
        heading.setBounds(250, 30, 500, 50);
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        add(heading);

        JLabel name = new JLabel("Student Name");
        name.setBounds(50, 150, 150, 30);
        name.setFont(new Font("Arial", Font.BOLD, 20));
        add(name);

        textFieldName = new JTextField();
        textFieldName.setBounds(250, 150, 150, 30);
        add(textFieldName);

        JLabel roll = new JLabel("Roll Number");
        roll.setBounds(450, 150, 150, 30);
        roll.setFont(new Font("Arial", Font.BOLD, 20));
        add(roll);

        textFieldRoll = new JTextField();
        textFieldRoll.setBounds(650, 150, 150, 30);
        add(textFieldRoll);

        JLabel course = new JLabel("Course");
        course.setBounds(50, 200, 100, 30);
        course.setFont(new Font("Arial", Font.BOLD, 20));
        add(course);

        String[] courses = {"B.Tech", "BBA", "BCA", "B.Com", "B.Sc", "BA", "M.Tech", "MBA", "MCA", "M.Com", "M.Sc", "MA"};
        comboBoxCourse = new JComboBox(courses);
        comboBoxCourse.setBounds(250, 200, 150, 30);
        add(comboBoxCourse);

        JLabel branch = new JLabel("Branch");
        branch.setBounds(450, 200, 100, 30);
        branch.setFont(new Font("Arial", Font.BOLD, 20));
        add(branch);

        String[] branches = {"Computer Science", "Electronics", "Mechanical", "Civil", "Electrical", "Information Technology", "Business Administration", "Commerce", "Science", "Arts"};
        comboBoxBranch = new JComboBox(branches);
        comboBoxBranch.setBounds(650, 200, 150, 30);
        add(comboBoxBranch);

        JLabel amount = new JLabel("Total Amount");
        amount.setBounds(50, 250, 150, 30);
        amount.setFont(new Font("Arial", Font.BOLD, 20));
        add(amount);

        textFieldAmount = new JTextField();
        textFieldAmount.setBounds(250, 250, 150, 30);
        add(textFieldAmount);

        JLabel paid = new JLabel("Amount Paid");
        paid.setBounds(450, 250, 150, 30);
        paid.setFont(new Font("Arial", Font.BOLD, 20));
        add(paid);

        textFieldPaid = new JTextField();
        textFieldPaid.setBounds(650, 250, 150, 30);
        add(textFieldPaid);

        JLabel due = new JLabel("Amount Due");
        due.setBounds(50, 300, 150, 30);
        due.setFont(new Font("Arial", Font.BOLD, 20));
        add(due);

        textFieldDue = new JTextField();
        textFieldDue.setBounds(250, 300, 150, 30);
        add(textFieldDue);

        submit = new JButton("Submit");
        submit.setBounds(250, 400, 120, 40);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 400, 120, 40);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submit) {
            String name = textFieldName.getText();
            String roll = textFieldRoll.getText();
            String course = (String) comboBoxCourse.getSelectedItem();
            String branch = (String) comboBoxBranch.getSelectedItem();
            String amount = textFieldAmount.getText();
            String paid = textFieldPaid.getText();
            String due = textFieldDue.getText();

            if (name.isEmpty() || roll.isEmpty() || amount.isEmpty() || paid.isEmpty() || due.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill all the fields");
                return;
            }

            try {
                Database db = new Database();
                String query = "INSERT INTO studentfee VALUES ('" + name + "', '" + roll + "', '" + course + "', '" + 
                              branch + "', '" + amount + "', '" + paid + "', '" + due + "')";
                db.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Fee Details Added Successfully");
                setVisible(false);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentFee();
    }
}
