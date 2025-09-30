package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrames implements ActionListener {

    JTextField textFieldName;
    JPasswordField passwordField;
    JButton login, back;

    Login(){
        JLabel labelName = new JLabel("Username");
        labelName.setBounds(40,20,100,20);
        add(labelName);

        textFieldName = new JTextField();
        textFieldName.setBounds(150,20,150,20);
        add(textFieldName);

        JLabel labelPassword = new JLabel("Password");
        labelPassword.setBounds(40,70,100,20);
        add(labelPassword);

        passwordField = new JPasswordField();
        passwordField.setBounds(150,70,150,20);
        add(passwordField);

        login = new JButton("Login");
        login.setBounds(40,140,120,30);
        login.setBackground(Color.black);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

        back = new JButton("Back");
        back.setBounds(180,140,120,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        // Login Icon
        try {
            ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
            if (i1.getImage() != null) {
                Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
                ImageIcon i3 = new ImageIcon(i2);
                JLabel img = new JLabel(i3);
                img.setBounds(350,20,200,200);
                add(img);
            }
        } catch (Exception e) {
            System.out.println("Login icon not found, continuing without it");
        }

        // Background Image
        try {
            ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/loginback.jpg"));
            if (i11.getImage() != null) {
                Image i22 = i11.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
                ImageIcon i33 = new ImageIcon(i22);
                JLabel image = new JLabel(i33);
                image.setBounds(0,0,600,300);
                add(image);
            }
        } catch (Exception e) {
            System.out.println("Background image not found, continuing without it");
        }

        setSize(600,300);
        setLocation(500,200);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==login){
           String username = textFieldName.getText();
           String password = new String(passwordField.getPassword());

           // Check for empty fields
           if(username.isEmpty() || password.isEmpty()){
               JOptionPane.showMessageDialog(null, "Please enter both username and password");
               return;
           }

           String query = "select * from login where username='"+username+"' and password='"+password+"'";
           try{
               Database db = new Database();
               if(db.connection != null && db.statement != null){
                   java.sql.ResultSet resultSet = db.statement.executeQuery(query);
                   if (resultSet.next()){
                       setVisible(false);
                       JOptionPane.showMessageDialog(null, "Login Successful!");
                       new main_class();
                   }else {
                       JOptionPane.showMessageDialog(null, "Wrong Username or Password");
                   }
               } else {
                   JOptionPane.showMessageDialog(null, "Database connection failed. Please check your database setup.");
               }
           }catch (Exception E){
               JOptionPane.showMessageDialog(null, "Database error: " + E.getMessage());
               E.printStackTrace();
           }
        } else if(e.getSource()==back){
            setVisible(false);
            // Add navigation back to splash screen or exit
            System.exit(0);
        }
    }

    public static void main(String[] args){
        new Login();
    }
}