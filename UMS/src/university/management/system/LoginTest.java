package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginTest extends JFrames implements ActionListener {

    JTextField textFieldName;
    JPasswordField passwordField;
    JButton login, back;

    LoginTest(){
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

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/login.png"));
        Image i2 = i1.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(350,20,200,200);
        add(img);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/loginback.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel image = new JLabel(i33);
        image.setBounds(0,0,600,300);
        add(image);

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

           // Simple test authentication (no database required)
           if(username.equals("admin") && password.equals("admin")){
               setVisible(false);
               JOptionPane.showMessageDialog(null, "Login Successful!");
               // Add navigation to main application here
           } else {
               JOptionPane.showMessageDialog(null, "Wrong Username or Password\nTry: admin/admin");
           }
        } else if(e.getSource()==back){
            setVisible(false);
            System.exit(0);
        }
    }

    public static void main(String[] args){
        new LoginTest();
    }
}
