package university.management.system;

// import net.proteanit.sql.DbUtils; // Commented out due to missing dependency

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class TeacherLeaveDetails extends JFrame implements ActionListener {

    Choice choiceEmpID;
    JTable table;
    JButton search , cancel, print;



    TeacherLeaveDetails(){
        getContentPane().setBackground(new Color(250,172,206));

        JLabel heading = new JLabel("Search by Employee ID");
        heading.setBounds(20,20,150,20);
        add(heading);

        choiceEmpID = new Choice();
        choiceEmpID.setBounds(180,20,150,20);
        add(choiceEmpID);

        try{
            Database db = new Database();
            ResultSet resultSet = db.statement.executeQuery("select * from teacher");
            while(resultSet.next()){
                choiceEmpID.add(resultSet.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        table = new JTable();
        try{
            Database db = new Database();
            ResultSet resultSet = db.statement.executeQuery("select * from teacherleave");
            // Create a simple table model without external dependencies
            String[] columns = {"Employee ID", "Date", "Time Duration"};
            Object[][] data = {};
            table.setModel(new javax.swing.table.DefaultTableModel(data, columns));
            
            // Populate table manually
            java.util.Vector<Object[]> rows = new java.util.Vector<>();
            while(resultSet.next()) {
                Object[] row = {
                    resultSet.getString("empId"),
                    resultSet.getString("date"),
                    resultSet.getString("time")
                };
                rows.add(row);
            }
            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) table.getModel();
            for(Object[] row : rows) {
                model.addRow(row);
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0,100,900,600);
        add(scrollPane);

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);


        cancel = new JButton("Cancel");
        cancel.setBounds(220,70,80,20);
        cancel.addActionListener(this);
        add(cancel);





        setSize(900,700);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
    if(e.getSource()==search){
        String q = "select * from teacherleave where empId='"+choiceEmpID.getSelectedItem()+"'";
        try{
           Database db = new Database();
           ResultSet resultSet = db.statement.executeQuery(q);
           
           // Create table model manually
           String[] columns = {"Employee ID", "Date", "Time Duration"};
           javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel(new Object[][]{}, columns);
           table.setModel(model);
           
           // Clear existing data
           model.setRowCount(0);
           
           // Add search results
           while(resultSet.next()) {
               Object[] row = {
                   resultSet.getString("empId"),
                   resultSet.getString("date"),
                   resultSet.getString("time")
               };
               model.addRow(row);
           }
        }catch (Exception E){
            E.printStackTrace();
        }
     }else if(e.getSource()==print){
        try{
            table.print();
        }catch(Exception E){
            E.printStackTrace();
        }

        }else{
            setVisible(false);
     }
    }
    public static void main(String[] args){
        new TeacherLeaveDetails();
    }
}

